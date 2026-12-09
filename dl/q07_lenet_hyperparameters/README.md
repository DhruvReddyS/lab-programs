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
        keras.layers.Conv2D(120, (5, 5), activation="tanh"),
        keras.layers.Flatten(),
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
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.2212 - loss: 2.5864
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.2678 - loss: 2.2866
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.2622 - loss: 2.4209
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.2742 - loss: 2.6356
Learning rate: 0.1 Batch size: 64 Epochs: 3 Accuracy: 0.2741999924182892
Epoch 1/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.8715 - loss: 0.4118
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.9339 - loss: 0.2200
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.9466 - loss: 0.1806
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9352 - loss: 0.2167
Learning rate: 0.01 Batch size: 64 Epochs: 3 Accuracy: 0.9351999759674072
Epoch 1/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.8371 - loss: 0.5907
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9221 - loss: 0.2676
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9401 - loss: 0.1981
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9405 - loss: 0.1978
Learning rate: 0.001 Batch size: 64 Epochs: 3 Accuracy: 0.940500020980835
Changing batch size:
Epoch 1/3
625/625 ━━━━━━━━━━━━━━━━━━━━ 1s 2ms/step - accuracy: 0.8773 - loss: 0.4156
Epoch 2/3
625/625 ━━━━━━━━━━━━━━━━━━━━ 1s 2ms/step - accuracy: 0.9445 - loss: 0.1903
Epoch 3/3
625/625 ━━━━━━━━━━━━━━━━━━━━ 1s 2ms/step - accuracy: 0.9620 - loss: 0.1273
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9542 - loss: 0.1502
Learning rate: 0.001 Batch size: 16 Epochs: 3 Accuracy: 0.954200029373169
Epoch 1/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.8315 - loss: 0.5874
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.9220 - loss: 0.2664
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 3ms/step - accuracy: 0.9404 - loss: 0.1991
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9388 - loss: 0.1964
Learning rate: 0.001 Batch size: 64 Epochs: 3 Accuracy: 0.9387999773025513
Epoch 1/3
40/40 ━━━━━━━━━━━━━━━━━━━━ 1s 11ms/step - accuracy: 0.6855 - loss: 1.1300
Epoch 2/3
40/40 ━━━━━━━━━━━━━━━━━━━━ 0s 8ms/step - accuracy: 0.8800 - loss: 0.4072
Epoch 3/3
40/40 ━━━━━━━━━━━━━━━━━━━━ 0s 8ms/step - accuracy: 0.9056 - loss: 0.3220
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9128 - loss: 0.3038
Learning rate: 0.001 Batch size: 256 Epochs: 3 Accuracy: 0.9128000140190125
Changing epochs:
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.8238 - loss: 0.6071
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9016 - loss: 0.3343
Learning rate: 0.001 Batch size: 64 Epochs: 1 Accuracy: 0.9016000032424927
Epoch 1/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.8069 - loss: 0.6465
Epoch 2/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9168 - loss: 0.2794
Epoch 3/3
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.9385 - loss: 0.2079
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - accuracy: 0.9381 - loss: 0.1999
Learning rate: 0.001 Batch size: 64 Epochs: 3 Accuracy: 0.9380999803543091
Epoch 1/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.8167 - loss: 0.6157
Epoch 2/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9206 - loss: 0.2749
Epoch 3/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9377 - loss: 0.2053
Epoch 4/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9516 - loss: 0.1600
Epoch 5/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.9628 - loss: 0.1271
313/313 ━━━━━━━━━━━━━━━━━━━━ 0s 989us/step - accuracy: 0.9520 - loss: 0.1480
Learning rate: 0.001 Batch size: 64 Epochs: 5 Accuracy: 0.9520000219345093
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
