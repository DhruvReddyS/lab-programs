# Q6: Implement Object recognition for (cat vs dog dataset)

**Aim:** A CNN learns to tell cats from dogs using the cat and dog photos of the CIFAR-10 dataset (10,000 training images), then predicts on test images.

## Code

Download: [cat_vs_dog.ipynb](cat_vs_dog.ipynb)

```python
import numpy as np
import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.cifar10.load_data()
y_train, y_test = y_train.flatten(), y_test.flatten()

cat, dog = 3, 5
train = (y_train == cat) | (y_train == dog)
test = (y_test == cat) | (y_test == dog)
x_train, y_train = x_train[train] / 255, (y_train[train] == dog).astype(int)
x_test, y_test = x_test[test] / 255, (y_test[test] == dog).astype(int)
print("Training images:", len(x_train), "Test images:", len(x_test))

model = keras.Sequential([
    keras.Input(shape=(32, 32, 3)),
    keras.layers.Conv2D(32, (3, 3), activation="relu"),
    keras.layers.MaxPooling2D((2, 2)),
    keras.layers.Conv2D(64, (3, 3), activation="relu"),
    keras.layers.MaxPooling2D((2, 2)),
    keras.layers.Flatten(),
    keras.layers.Dense(64, activation="relu"),
    keras.layers.Dense(1, activation="sigmoid"),
])
model.compile(optimizer="adam", loss="binary_crossentropy", metrics=["accuracy"])
model.summary()

history = model.fit(x_train, y_train, epochs=10, batch_size=64, validation_split=0.1, verbose=2)

loss, acc = model.evaluate(x_test, y_test, verbose=0)
print("Test loss:", loss)
print("Test accuracy:", acc)

names = np.array(["cat", "dog"])
pred = (model.predict(x_test[:10], verbose=0).flatten() > 0.5).astype(int)
print("Predicted:", names[pred])
print("Actual:   ", names[y_test[:10]])

plt.subplot(1, 2, 1)
plt.plot(history.history["accuracy"], label="Train")
plt.plot(history.history["val_accuracy"], label="Validation")
plt.title("Accuracy")
plt.legend()
plt.subplot(1, 2, 2)
plt.plot(history.history["loss"], label="Train")
plt.plot(history.history["val_loss"], label="Validation")
plt.title("Loss")
plt.legend()
plt.show()
```

## Output
```text
Training images: 10000 Test images: 2000
Model: "sequential"
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━┓
┃ Layer (type)                    ┃ Output Shape           ┃       Param # ┃
┡━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━┩
│ conv2d (Conv2D)                 │ (None, 30, 30, 32)     │           896 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ max_pooling2d (MaxPooling2D)    │ (None, 15, 15, 32)     │             0 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ conv2d_1 (Conv2D)               │ (None, 13, 13, 64)     │        18,496 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ max_pooling2d_1 (MaxPooling2D)  │ (None, 6, 6, 64)       │             0 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ flatten (Flatten)               │ (None, 2304)           │             0 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense (Dense)                   │ (None, 64)             │       147,520 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense_1 (Dense)                 │ (None, 1)              │            65 │
└─────────────────────────────────┴────────────────────────┴───────────────┘
 Total params: 166,977 (652.25 KB)
 Trainable params: 166,977 (652.25 KB)
 Non-trainable params: 0 (0.00 B)
Epoch 1/10
141/141 - 1s - 10ms/step - accuracy: 0.5969 - loss: 0.6640 - val_accuracy: 0.6550 - val_loss: 0.6254
Epoch 2/10
141/141 - 1s - 7ms/step - accuracy: 0.6679 - loss: 0.6057 - val_accuracy: 0.7000 - val_loss: 0.5853
Epoch 3/10
141/141 - 1s - 7ms/step - accuracy: 0.7034 - loss: 0.5661 - val_accuracy: 0.7140 - val_loss: 0.5701
Epoch 4/10
141/141 - 1s - 7ms/step - accuracy: 0.7262 - loss: 0.5400 - val_accuracy: 0.7030 - val_loss: 0.5640
Epoch 5/10
141/141 - 1s - 7ms/step - accuracy: 0.7429 - loss: 0.5131 - val_accuracy: 0.7150 - val_loss: 0.5519
Epoch 6/10
141/141 - 1s - 7ms/step - accuracy: 0.7616 - loss: 0.4866 - val_accuracy: 0.7290 - val_loss: 0.5359
Epoch 7/10
141/141 - 1s - 7ms/step - accuracy: 0.7768 - loss: 0.4617 - val_accuracy: 0.7380 - val_loss: 0.5309
Epoch 8/10
141/141 - 1s - 7ms/step - accuracy: 0.7950 - loss: 0.4368 - val_accuracy: 0.7370 - val_loss: 0.5317
Epoch 9/10
141/141 - 1s - 7ms/step - accuracy: 0.8062 - loss: 0.4152 - val_accuracy: 0.7410 - val_loss: 0.5344
Epoch 10/10
141/141 - 1s - 8ms/step - accuracy: 0.8227 - loss: 0.3931 - val_accuracy: 0.7270 - val_loss: 0.5528
Test loss: 0.5508654117584229
Test accuracy: 0.734499990940094
Predicted: ['cat' 'cat' 'dog' 'dog' 'cat' 'dog' 'dog' 'dog' 'cat' 'dog']
Actual:    ['cat' 'cat' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog' 'cat']
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
