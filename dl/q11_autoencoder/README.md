# Q11: Autoencoder Algorithm for encoding the real world data

**Aim:** An autoencoder compresses each 784-pixel MNIST image into 32 numbers (encoding) and rebuilds the image from them (decoding).

## Code

### autoencoder.py  (notebook: [autoencoder.ipynb](autoencoder.ipynb))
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
print("\nOriginal size :", x_test.shape[1], "values per image")
print("Encoded size  :", codes.shape[1], "values per image")
print("Encoded first image:", codes[0].round(2))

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

## How to run (Anaconda, Jupyter Notebook)

1. Open Anaconda Navigator and click Launch under Jupyter Notebook. It opens in the browser. (Or type jupyter notebook in Anaconda Prompt.)

2. Click New, then Python 3 (ipykernel) to create a new notebook

3. One time only: in the first cell run this to install TensorFlow (Shift+Enter). When it finishes, click Kernel, then Restart Kernel. Skip this if import tensorflow already works.

```python
%pip install tensorflow
```

4. Paste the full code into a new cell and press Shift+Enter to run it. Or download autoencoder.ipynb above and open it from the Jupyter file list.

   - The first run downloads the dataset, so the PC needs internet once.
   - The graph appears right below the cell.
   - Training prints one line per epoch; wait until the last lines appear.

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
211/211 - 1s - 3ms/step - loss: 0.2849 - val_loss: 0.1952
Epoch 2/5
211/211 - 0s - 2ms/step - loss: 0.1755 - val_loss: 0.1582
Epoch 3/5
211/211 - 0s - 2ms/step - loss: 0.1483 - val_loss: 0.1383
Epoch 4/5
211/211 - 0s - 2ms/step - loss: 0.1323 - val_loss: 0.1257
Epoch 5/5
211/211 - 1s - 3ms/step - loss: 0.1217 - val_loss: 0.1172

Original size : 784 values per image
Encoded size  : 32 values per image
Encoded first image: [ 0.87  5.12  3.45  0.    5.7   4.22  3.62  5.74  0.83  5.52  2.63  8.48
  1.05  5.63  5.83  5.55  3.1   2.3   4.65  0.82  5.77  3.41  1.16  0.
  2.22  8.72  0.    3.92  6.73 16.44  5.81  3.81]
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
