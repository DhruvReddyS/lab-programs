# Q11: Autoencoder Algorithm for encoding the real world data

**Aim:** An autoencoder compresses each 784-pixel MNIST image into 32 numbers (encoding) and rebuilds the image from them (decoding).

## Code

Download: [autoencoder.ipynb](autoencoder.ipynb)

```python
import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, _), (x_test, _) = keras.datasets.mnist.load_data()
x_train = x_train.reshape(-1, 784).astype("float32") / 255
x_test = x_test.reshape(-1, 784).astype("float32") / 255

inputs = keras.Input(shape=(784,))
encoded = keras.layers.Dense(32, activation="relu")(inputs)
decoded = keras.layers.Dense(784, activation="sigmoid")(encoded)

autoencoder = keras.Model(inputs, decoded)
encoder = keras.Model(inputs, encoded)
autoencoder.compile(optimizer="adam", loss="binary_crossentropy")
autoencoder.summary()

autoencoder.fit(x_train, x_train, epochs=5, batch_size=256, validation_split=0.1, verbose=2)

codes = encoder.predict(x_test[:5], verbose=0)
images = autoencoder.predict(x_test[:5], verbose=0)
print("Original size:", x_test.shape[1])
print("Encoded size:", codes.shape[1])
print("Encoded first image:", codes[0])

for i in range(5):
    plt.subplot(2, 5, i + 1)
    plt.imshow(x_test[i].reshape(28, 28), cmap="gray")
    plt.axis("off")
    plt.subplot(2, 5, i + 6)
    plt.imshow(images[i].reshape(28, 28), cmap="gray")
    plt.axis("off")
plt.suptitle("Top: original    Bottom: reconstructed")
plt.show()
```

## Output
```text
Model: "functional"
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━┓
┃ Layer (type)                    ┃ Output Shape           ┃       Param # ┃
┡━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━┩
│ input_layer (InputLayer)        │ (None, 784)            │             0 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense (Dense)                   │ (None, 32)             │        25,120 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense_1 (Dense)                 │ (None, 784)            │        25,872 │
└─────────────────────────────────┴────────────────────────┴───────────────┘
 Total params: 50,992 (199.19 KB)
 Trainable params: 50,992 (199.19 KB)
 Non-trainable params: 0 (0.00 B)
Epoch 1/5
211/211 - 1s - 3ms/step - loss: 0.2874 - val_loss: 0.1982
Epoch 2/5
211/211 - 1s - 3ms/step - loss: 0.1782 - val_loss: 0.1612
Epoch 3/5
211/211 - 1s - 3ms/step - loss: 0.1499 - val_loss: 0.1396
Epoch 4/5
211/211 - 1s - 3ms/step - loss: 0.1336 - val_loss: 0.1270
Epoch 5/5
211/211 - 1s - 3ms/step - loss: 0.1227 - val_loss: 0.1178
Original size: 784
Encoded size: 32
Encoded first image: [ 1.0748475   7.0591464   6.62459    10.315553    1.5391895   3.4617858
  1.8155617   3.0285685   2.626862    5.4164476   8.659576    5.9344063
  4.3892093   0.          0.40816382  8.324782    3.6162798   0.
 10.638602    2.1179712   0.          2.333359    7.274459    3.457661
  3.733046    1.0364305   0.02601086  5.096248    7.6437974  10.026939
  4.465686    3.6339374 ]
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
