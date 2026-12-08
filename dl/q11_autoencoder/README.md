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
encoder.summary()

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
Model: "functional_1"
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━┓
┃ Layer (type)                    ┃ Output Shape           ┃       Param # ┃
┡━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━┩
│ input_layer (InputLayer)        │ (None, 784)            │             0 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense (Dense)                   │ (None, 32)             │        25,120 │
└─────────────────────────────────┴────────────────────────┴───────────────┘
 Total params: 25,120 (98.12 KB)
 Trainable params: 25,120 (98.12 KB)
 Non-trainable params: 0 (0.00 B)
Epoch 1/5
211/211 - 1s - 3ms/step - loss: 0.2844 - val_loss: 0.1945
Epoch 2/5
211/211 - 0s - 2ms/step - loss: 0.1761 - val_loss: 0.1595
Epoch 3/5
211/211 - 0s - 2ms/step - loss: 0.1498 - val_loss: 0.1398
Epoch 4/5
211/211 - 1s - 3ms/step - loss: 0.1337 - val_loss: 0.1268
Epoch 5/5
211/211 - 1s - 3ms/step - loss: 0.1227 - val_loss: 0.1179
Original size: 784
Encoded size: 32
Encoded first image: [ 7.528402    2.0372062   4.1434946   9.220621    6.8737054   1.8264987
  2.7995481   0.          2.434255    4.5538063   0.          2.9246125
  5.67615     0.5704513   0.          2.6374748   5.9711003   0.38246438
 11.972855    2.6742768   3.4727526   3.6885314   3.8538342   9.22521
  1.6001372   0.8503635   2.2649384   7.4439206   5.755661    6.2532372
  5.7516227   9.1565275 ]
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
