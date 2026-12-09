# Q9: Text Classification using RNN - IMDB Dataset

**Aim:** Movie reviews are converted to word sequences, and an Embedding + SimpleRNN model classifies each review as positive or negative.

## Code

Download: [rnn_imdb.ipynb](rnn_imdb.ipynb)

```python
import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.imdb.load_data(num_words=10000)
x_train = keras.utils.pad_sequences(x_train, maxlen=200)
x_test = keras.utils.pad_sequences(x_test, maxlen=200)

model = keras.Sequential([
    keras.Input(shape=(200,)),
    keras.layers.Embedding(10000, 32),
    keras.layers.SimpleRNN(32),
    keras.layers.Dense(1, activation="sigmoid"),
])
model.compile(optimizer="adam", loss="binary_crossentropy", metrics=["accuracy"])
model.summary()

history = model.fit(x_train, y_train, epochs=3, batch_size=64)

loss, acc = model.evaluate(x_test, y_test)
print("Test loss:", loss)
print("Test accuracy:", acc)

pred = model.predict(x_test[:10])
print("Predicted:", (pred.flatten() > 0.5).astype(int))
print("Actual:   ", y_test[:10])
print("1 = positive review, 0 = negative review")

plt.plot(history.history["accuracy"], label="Accuracy")
plt.plot(history.history["loss"], label="Loss")
plt.xlabel("Epoch")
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
│ simple_rnn (SimpleRNN)          │ (None, 32)             │         2,080 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense (Dense)                   │ (None, 1)              │            33 │
└─────────────────────────────────┴────────────────────────┴───────────────┘
 Total params: 322,113 (1.23 MB)
 Trainable params: 322,113 (1.23 MB)
 Non-trainable params: 0 (0.00 B)
Epoch 1/3
391/391 ━━━━━━━━━━━━━━━━━━━━ 5s 11ms/step - accuracy: 0.7068 - loss: 0.5512
Epoch 2/3
391/391 ━━━━━━━━━━━━━━━━━━━━ 4s 10ms/step - accuracy: 0.8239 - loss: 0.4037
Epoch 3/3
391/391 ━━━━━━━━━━━━━━━━━━━━ 4s 9ms/step - accuracy: 0.8138 - loss: 0.4149
782/782 ━━━━━━━━━━━━━━━━━━━━ 1s 2ms/step - accuracy: 0.8218 - loss: 0.4237
Test loss: 0.4237205386161804
Test accuracy: 0.8218399882316589
1/1 ━━━━━━━━━━━━━━━━━━━━ 0s 35ms/step
Predicted: [0 1 1 0 1 1 1 0 1 1]
Actual:    [0 1 1 0 1 1 1 0 0 1]
1 = positive review, 0 = negative review
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
