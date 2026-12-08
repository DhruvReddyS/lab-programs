# Q7: Experiment with different values for hyperparameters like learning rate, batch size and number of epochs (LeNet)

**Aim:** The LeNet-5 CNN is trained on MNIST several times with different learning rates, batch sizes and epochs, and the test accuracy of each run is compared.

## Code

### lenet.py  (notebook: [lenet.ipynb](lenet.ipynb))
```python
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.mnist.load_data()
x_train = x_train[:10000].reshape(-1, 28, 28, 1).astype("float32") / 255
y_train = y_train[:10000]
x_test = x_test.reshape(-1, 28, 28, 1).astype("float32") / 255


def lenet():
    return keras.Sequential([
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


experiments = [
    (0.1, 64, 3),
    (0.01, 64, 3),
    (0.001, 64, 3),
    (0.001, 16, 3),
    (0.001, 256, 3),
    (0.001, 64, 1),
    (0.001, 64, 5),
]

results = []
for lr, batch_size, epochs in experiments:
    model = lenet()
    model.compile(optimizer=keras.optimizers.Adam(learning_rate=lr),
                  loss="sparse_categorical_crossentropy", metrics=["accuracy"])
    model.fit(x_train, y_train, epochs=epochs, batch_size=batch_size, verbose=0)
    loss, acc = model.evaluate(x_test, y_test, verbose=0)
    print(f"lr={lr}, batch_size={batch_size}, epochs={epochs} -> test accuracy={acc:.4f}")
    results.append((lr, batch_size, epochs, acc))

print("\nLearning rate | Batch size | Epochs | Accuracy")
for lr, batch_size, epochs, acc in results:
    print(f"{lr:<13} | {batch_size:<10} | {epochs:<6} | {acc:.4f}")

best = max(results, key=lambda r: r[3])
print(f"\nBest: lr={best[0]}, batch_size={best[1]}, epochs={best[2]}, accuracy={best[3]:.4f}")
```

## How to run (Anaconda, Jupyter Notebook)

1. Open Anaconda Navigator and click Launch under Jupyter Notebook. It opens in the browser. (Or type jupyter notebook in Anaconda Prompt.)

2. Click New, then Python 3 (ipykernel) to create a new notebook

3. One time only: in the first cell run this to install TensorFlow (Shift+Enter). When it finishes, click Kernel, then Restart Kernel. Skip this if import tensorflow already works.

```python
%pip install tensorflow
```

4. Paste the full code into a new cell and press Shift+Enter to run it. Or download lenet.ipynb above and open it from the Jupyter file list.

   - The first run downloads the dataset, so the PC needs internet once.
   - Training prints one line per epoch; wait until the last lines appear.

## Output
```text
lr=0.1, batch_size=64, epochs=3 -> test accuracy=0.1028
lr=0.01, batch_size=64, epochs=3 -> test accuracy=0.9489
lr=0.001, batch_size=64, epochs=3 -> test accuracy=0.9390
lr=0.001, batch_size=16, epochs=3 -> test accuracy=0.9480
lr=0.001, batch_size=256, epochs=3 -> test accuracy=0.9140
lr=0.001, batch_size=64, epochs=1 -> test accuracy=0.9030
lr=0.001, batch_size=64, epochs=5 -> test accuracy=0.9521

Learning rate | Batch size | Epochs | Accuracy
0.1           | 64         | 3      | 0.1028
0.01          | 64         | 3      | 0.9489
0.001         | 64         | 3      | 0.9390
0.001         | 16         | 3      | 0.9480
0.001         | 256        | 3      | 0.9140
0.001         | 64         | 1      | 0.9030
0.001         | 64         | 5      | 0.9521

Best: lr=0.001, batch_size=64, epochs=5, accuracy=0.9521
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
