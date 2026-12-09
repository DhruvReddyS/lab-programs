# Q11: Autoencoder Algorithm for encoding the real world data

**Aim:** An autoencoder compresses each 784-pixel MNIST image into 32 numbers (encoding) and rebuilds the image from them (decoding).

## Code

Download: [autoencoder.ipynb](autoencoder.ipynb)

```python
import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.mnist.load_data()

x_train = x_train.reshape(-1, 784) / 255
x_test = x_test.reshape(-1, 784) / 255

model = keras.Sequential([
    keras.Input(shape=(784,)),                     # Input
    keras.layers.Dense(32, activation="relu"),      # Encoder
    keras.layers.Dense(784, activation="sigmoid")   # Decoder
])

model.compile(optimizer="adam", loss="binary_crossentropy")
model.fit(x_train, x_train, epochs=5, batch_size=256)

pred = model.predict(x_test[:1])

plt.subplot(121)
plt.imshow(x_test[0].reshape(28, 28), cmap="gray")
plt.title("Original")

plt.subplot(122)
plt.imshow(pred[0].reshape(28, 28), cmap="gray")
plt.title("Reconstructed")

plt.show()
```

## Output
```text
Epoch 1/5
235/235 ━━━━━━━━━━━━━━━━━━━━ 1s 2ms/step - loss: 0.2745
Epoch 2/5
235/235 ━━━━━━━━━━━━━━━━━━━━ 0s 2ms/step - loss: 0.1715
Epoch 3/5
235/235 ━━━━━━━━━━━━━━━━━━━━ 0s 2ms/step - loss: 0.1433
Epoch 4/5
235/235 ━━━━━━━━━━━━━━━━━━━━ 0s 2ms/step - loss: 0.1278
Epoch 5/5
235/235 ━━━━━━━━━━━━━━━━━━━━ 0s 2ms/step - loss: 0.1185
1/1 ━━━━━━━━━━━━━━━━━━━━ 0s 13ms/step
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
