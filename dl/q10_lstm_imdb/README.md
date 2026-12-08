# Q10: Text Classification using LSTM - IMDB Dataset

**Aim:** Same as the RNN program, but with an LSTM layer, which remembers long sentences better than a SimpleRNN.

## Code

Download: [lstm_imdb.ipynb](lstm_imdb.ipynb)

```python
import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.imdb.load_data(num_words=10000)
x_train = keras.utils.pad_sequences(x_train, maxlen=200)
x_test = keras.utils.pad_sequences(x_test, maxlen=200)

model = keras.Sequential([
    keras.Input(shape=(200,)),
    keras.layers.Embedding(10000, 32),
    keras.layers.LSTM(32),
    keras.layers.Dense(1, activation="sigmoid"),
])
model.compile(optimizer="adam", loss="binary_crossentropy", metrics=["accuracy"])
model.summary()

history = model.fit(x_train, y_train, epochs=3, batch_size=64, validation_split=0.2, verbose=2)

loss, acc = model.evaluate(x_test, y_test, verbose=0)
print("Test loss:", loss)
print("Test accuracy:", acc)

pred = model.predict(x_test[:10], verbose=0)
print("Predicted:", (pred.flatten() > 0.5).astype(int))
print("Actual:   ", y_test[:10])
print("1 = positive review, 0 = negative review")

plt.subplot(1, 2, 1)
plt.plot(history.history["accuracy"], label="Train")
plt.plot(history.history["val_accuracy"], label="Validation")
plt.title("Accuracy")
plt.legend()
plt.subplot(1, 2, 2)
plt.plot(history.history["loss"], label="Train")
plt.plot(history.history["val_loss"], label="Validation")
plt.title("Loss")
plt.legend()
plt.show()
```

## Output
```text
Model: "sequential"
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━┓
┃ Layer (type)                    ┃ Output Shape           ┃       Param # ┃
┡━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━┩
│ embedding (Embedding)           │ (None, 200, 32)        │       320,000 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ lstm (LSTM)                     │ (None, 32)             │         8,320 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense (Dense)                   │ (None, 1)              │            33 │
└─────────────────────────────────┴────────────────────────┴───────────────┘
 Total params: 328,353 (1.25 MB)
 Trainable params: 328,353 (1.25 MB)
 Non-trainable params: 0 (0.00 B)
Epoch 1/3
313/313 - 7s - 23ms/step - accuracy: 0.7718 - loss: 0.4666 - val_accuracy: 0.8662 - val_loss: 0.3312
Epoch 2/3
313/313 - 7s - 21ms/step - accuracy: 0.8974 - loss: 0.2630 - val_accuracy: 0.8572 - val_loss: 0.3695
Epoch 3/3
313/313 - 7s - 21ms/step - accuracy: 0.9226 - loss: 0.2077 - val_accuracy: 0.8606 - val_loss: 0.4041
Test loss: 0.41354450583457947
Test accuracy: 0.8544800281524658
Predicted: [0 1 1 1 1 1 1 0 1 1]
Actual:    [0 1 1 0 1 1 1 0 0 1]
1 = positive review, 0 = negative review
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
