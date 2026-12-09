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
    model.fit(x_train, y_train, epochs=epochs, batch_size=batch_size)
    loss, acc = model.evaluate(x_test, y_test)
    print("Learning rate:", lr, "Batch size:", batch_size, "Epochs:", epochs, "Accuracy:", acc)


print("Changing learning rate:")
for lr in [0.1, 0.01, 0.001]:
    lenet(lr, 64, 3)

print("Changing batch size:")
for batch_size in [16, 64, 256]:
    lenet(0.001, batch_size, 3)

print("Changing epochs:")
for epochs in [1, 3, 5]:
    lenet(0.001, 64, epochs)
```

## Output
```text
Changing learning rate:
Epoch 1/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.1020 - loss: 2.9345
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.0978 - loss: 2.8462
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.0958 - loss: 2.8603
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 985us/step - accuracy: 0.1028 - loss: 3.0071
Learning rate: 0.1 Batch size: 64 Epochs: 3 Accuracy: 0.10279999673366547
Epoch 1/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.8714 - loss: 0.4174
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9351 - loss: 0.2145
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9481 - loss: 0.1759
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9377 - loss: 0.2107
Learning rate: 0.01 Batch size: 64 Epochs: 3 Accuracy: 0.9376999735832214
Epoch 1/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.8405 - loss: 0.5852
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9230 - loss: 0.2663
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9414 - loss: 0.1985
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 991us/step - accuracy: 0.9391 - loss: 0.1973
Learning rate: 0.001 Batch size: 64 Epochs: 3 Accuracy: 0.9391000270843506
Changing batch size:
Epoch 1/3
625/625 ━━━━━━━━━━━━━━━━━━━━ 1s 2ms/step - accuracy: 0.8754 - loss: 0.4258
Epoch 2/3
625/625 ━━━━━━━━━━━━━━━━━━━━ 1s 2ms/step - accuracy: 0.9418 - loss: 0.1957
Epoch 3/3
625/625 ━━━━━━━━━━━━━━━━━━━━ 1s 2ms/step - accuracy: 0.9618 - loss: 0.1327
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 989us/step - accuracy: 0.9481 - loss: 0.1723
Learning rate: 0.001 Batch size: 16 Epochs: 3 Accuracy: 0.9480999708175659
Epoch 1/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 5ms/step - accuracy: 0.8221 - loss: 0.6305
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.9218 - loss: 0.2677
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.9413 - loss: 0.2013
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9412 - loss: 0.1904
Learning rate: 0.001 Batch size: 64 Epochs: 3 Accuracy: 0.9412000179290771
Epoch 1/3
40/40 ━━━━━━━━━━━━━━━━━━━━ 1s 11ms/step - accuracy: 0.7374 - loss: 1.0531
Epoch 2/3
40/40 ━━━━━━━━━━━━━━━━━━━━ 0s 7ms/step - accuracy: 0.8882 - loss: 0.3861
Epoch 3/3
40/40 ━━━━━━━━━━━━━━━━━━━━ 1s 8ms/step - accuracy: 0.9129 - loss: 0.3061
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9158 - loss: 0.2876
Learning rate: 0.001 Batch size: 256 Epochs: 3 Accuracy: 0.9157999753952026
Changing epochs:
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.8159 - loss: 0.6300
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9066 - loss: 0.3163
Learning rate: 0.001 Batch size: 64 Epochs: 1 Accuracy: 0.9065999984741211
Epoch 1/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.8437 - loss: 0.5730
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.9258 - loss: 0.2570
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9435 - loss: 0.1893
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9456 - loss: 0.1831
Learning rate: 0.001 Batch size: 64 Epochs: 3 Accuracy: 0.9455999732017517
Epoch 1/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.8379 - loss: 0.5813
Epoch 2/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9251 - loss: 0.2620
Epoch 3/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9429 - loss: 0.1919
Epoch 4/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9545 - loss: 0.1459
Epoch 5/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.9678 - loss: 0.1136
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9557 - loss: 0.1395
Learning rate: 0.001 Batch size: 64 Epochs: 5 Accuracy: 0.9556999802589417
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
