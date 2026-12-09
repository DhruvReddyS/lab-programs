# Q4: Implement ANN (Artificial Neural Network) using Keras

**Aim:** A fully connected neural network (784 → 128 → 64 → 10) built with Keras classifies MNIST handwritten digits.

## Code

Download: [ann.ipynb](ann.ipynb)

```python
import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.mnist.load_data()
x_train = x_train.reshape(-1, 784) / 255
x_test = x_test.reshape(-1, 784) / 255

model = keras.Sequential([
    keras.Input(shape=(784,)),
    keras.layers.Dense(128, activation="relu"),
    keras.layers.Dense(64, activation="relu"),
    keras.layers.Dense(10, activation="softmax"),
])
model.compile(optimizer="adam", loss="sparse_categorical_crossentropy", metrics=["accuracy"])
model.summary()

history = model.fit(x_train, y_train, epochs=5, batch_size=32, validation_split=0.1, verbose=2)

loss, acc = model.evaluate(x_test, y_test, verbose=0)
print("Test loss:", loss)
print("Test accuracy:", acc)

pred = model.predict(x_test[:10], verbose=0).argmax(axis=1)
print("Predicted:", pred)
print("Actual:   ", y_test[:10])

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
│ dense (Dense)                   │ (None, 128)            │       100,480 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense_1 (Dense)                 │ (None, 64)             │         8,256 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense_2 (Dense)                 │ (None, 10)             │           650 │
└─────────────────────────────────┴────────────────────────┴───────────────┘
 Total params: 109,386 (427.29 KB)
 Trainable params: 109,386 (427.29 KB)
 Non-trainable params: 0 (0.00 B)
Epoch 1/5
1688/1688 - 2s - 1ms/step - accuracy: 0.9250 - loss: 0.2531 - val_accuracy: 0.9662 - val_loss: 0.1122
Epoch 2/5
1688/1688 - 2s - 1ms/step - accuracy: 0.9665 - loss: 0.1096 - val_accuracy: 0.9715 - val_loss: 0.0957
Epoch 3/5
1688/1688 - 2s - 1ms/step - accuracy: 0.9775 - loss: 0.0747 - val_accuracy: 0.9725 - val_loss: 0.0994
Epoch 4/5
1688/1688 - 2s - 995us/step - accuracy: 0.9837 - loss: 0.0533 - val_accuracy: 0.9728 - val_loss: 0.1025
Epoch 5/5
1688/1688 - 2s - 1ms/step - accuracy: 0.9878 - loss: 0.0399 - val_accuracy: 0.9712 - val_loss: 0.1096
Test loss: 0.11012490093708038
Test accuracy: 0.9685999751091003
Predicted: [7 2 1 0 4 1 4 9 4 9]
Actual:    [7 2 1 0 4 1 4 9 5 9]
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
