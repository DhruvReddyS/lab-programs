# Q6: Implement Object recognition for (cat vs dog dataset)

**Aim:** A CNN learns to tell cats from dogs using the cat and dog photos of the CIFAR-10 dataset (10,000 training images), then predicts on test images.

## Code

Download: [cat_vs_dog.ipynb](cat_vs_dog.ipynb)

```python
import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.cifar10.load_data()
y_train = y_train.flatten()
y_test = y_test.flatten()

# cat = 3, dog = 5
x_train = x_train[(y_train == 3) | (y_train == 5)] / 255
y_train = (y_train[(y_train == 3) | (y_train == 5)] == 5).astype(int)
x_test = x_test[(y_test == 3) | (y_test == 5)] / 255
y_test = (y_test[(y_test == 3) | (y_test == 5)] == 5).astype(int)

model = keras.Sequential([
    keras.Input(shape=(32, 32, 3)),
    keras.layers.Conv2D(32, (3, 3), activation="relu"),
    keras.layers.MaxPooling2D((2, 2)),
    keras.layers.Flatten(),
    keras.layers.Dense(64, activation="relu"),
    keras.layers.Dense(1, activation="sigmoid")
])

model.compile(optimizer="adam", loss="binary_crossentropy", metrics=["accuracy"])
h = model.fit(x_train, y_train, epochs=5, batch_size=64)

loss, acc = model.evaluate(x_test, y_test)
print("Loss:", loss, "Accuracy:", acc)

pred = model.predict(x_test[:10])
print("Predicted:", pred.flatten().round().astype(int))
print("Actual:", y_test[:10])
print("0 = cat, 1 = dog")

plt.plot(h.history["accuracy"], label="Accuracy")
plt.plot(h.history["loss"], label="Loss")
plt.legend()
plt.show()
```

## Output
```text
Epoch 1/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 4ms/step - accuracy: 0.5542 - loss: 0.6847
Epoch 2/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 5ms/step - accuracy: 0.6273 - loss: 0.6452
Epoch 3/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 5ms/step - accuracy: 0.6612 - loss: 0.6122
Epoch 4/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 5ms/step - accuracy: 0.6830 - loss: 0.5901
Epoch 5/5
157/157 ━━━━━━━━━━━━━━━━━━━━ 1s 6ms/step - accuracy: 0.6957 - loss: 0.5719
63/63 ━━━━━━━━━━━━━━━━━━━━ 0s 3ms/step - accuracy: 0.7035 - loss: 0.5763
Loss: 0.5763246417045593 Accuracy: 0.703499972820282
1/1 ━━━━━━━━━━━━━━━━━━━━ 0s 29ms/step
Predicted: [0 0 0 1 1 1 0 1 0 0]
Actual: [0 0 1 1 1 1 1 1 1 0]
0 = cat, 1 = dog
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
