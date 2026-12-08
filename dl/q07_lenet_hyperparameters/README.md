# Q7: Experiment with different values for hyperparameters like learning rate, batch size and number of epochs (LeNet)

**Aim:** The LeNet-5 CNN is trained on MNIST several times with different learning rates, batch sizes and epochs, and the test accuracy of each run is compared.

## Code

Download: [lenet.ipynb](lenet.ipynb)

```python
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.mnist.load_data()
x_train = x_train[:10000].reshape(-1, 28, 28, 1) / 255
y_train = y_train[:10000]
x_test = x_test.reshape(-1, 28, 28, 1) / 255


def lenet(lr, batch_size, epochs):
    model = keras.Sequential([
        keras.Input(shape=(28, 28, 1)),
        keras.layers.Conv2D(6, (5, 5), activation="tanh", padding="same"),
        keras.layers.AveragePooling2D((2, 2)),
        keras.layers.Conv2D(16, (5, 5), activation="tanh"),
        keras.layers.AveragePooling2D((2, 2)),
        keras.layers.Flatten(),
        keras.layers.Dense(120, activation="tanh"),
        keras.layers.Dense(84, activation="tanh"),
        keras.layers.Dense(10, activation="softmax"),
    ])
    model.compile(optimizer=keras.optimizers.Adam(learning_rate=lr),
                  loss="sparse_categorical_crossentropy", metrics=["accuracy"])
    model.fit(x_train, y_train, epochs=epochs, batch_size=batch_size, verbose=0)
    loss, acc = model.evaluate(x_test, y_test, verbose=0)
    print(f"Learning rate={lr:<6} Batch size={batch_size:<4} Epochs={epochs}  ->  Accuracy={acc:.4f}")
    return acc


print("Changing learning rate:")
for lr in [0.1, 0.01, 0.001]:
    lenet(lr, 64, 3)

print("\nChanging batch size:")
for batch_size in [16, 64, 256]:
    lenet(0.001, batch_size, 3)

print("\nChanging epochs:")
for epochs in [1, 3, 5]:
    lenet(0.001, 64, epochs)
```

## Output
```text
Changing learning rate:
Learning rate=0.1    Batch size=64   Epochs=3  ->  Accuracy=0.1028
Learning rate=0.01   Batch size=64   Epochs=3  ->  Accuracy=0.9431
Learning rate=0.001  Batch size=64   Epochs=3  ->  Accuracy=0.9421

Changing batch size:
Learning rate=0.001  Batch size=16   Epochs=3  ->  Accuracy=0.9488
Learning rate=0.001  Batch size=64   Epochs=3  ->  Accuracy=0.9425
Learning rate=0.001  Batch size=256  Epochs=3  ->  Accuracy=0.9148

Changing epochs:
Learning rate=0.001  Batch size=64   Epochs=1  ->  Accuracy=0.9073
Learning rate=0.001  Batch size=64   Epochs=3  ->  Accuracy=0.9426
Learning rate=0.001  Batch size=64   Epochs=5  ->  Accuracy=0.9488
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
