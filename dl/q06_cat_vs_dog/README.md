# Q6: Implement Object recognition for (cat vs dog dataset)

**Aim:** A CNN learns to tell cats from dogs using the cat and dog photos of the CIFAR-10 dataset (10,000 training images), then predicts on test images.

## Code

Download: [cat_vs_dog.ipynb](cat_vs_dog.ipynb)

```python
import numpy as np
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.cifar10.load_data()
y_train, y_test = y_train.flatten(), y_test.flatten()

cat, dog = 3, 5
train = (y_train == cat) | (y_train == dog)
test = (y_test == cat) | (y_test == dog)
x_train, y_train = x_train[train] / 255, (y_train[train] == dog).astype(int)
x_test, y_test = x_test[test] / 255, (y_test[test] == dog).astype(int)
print("Training images:", len(x_train), "| Test images:", len(x_test))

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

model.fit(x_train, y_train, epochs=10, batch_size=64, validation_split=0.1, verbose=2)

loss, acc = model.evaluate(x_test, y_test, verbose=0)
print(f"\nTest accuracy: {acc:.4f}")

names = np.array(["cat", "dog"])
pred = (model.predict(x_test[:10], verbose=0).flatten() > 0.5).astype(int)
print("Predicted:", names[pred])
print("Actual:   ", names[y_test[:10]])
```

## Output
```text
Training images: 10000 | Test images: 2000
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
141/141 - 1s - 10ms/step - accuracy: 0.5662 - loss: 0.6795 - val_accuracy: 0.6040 - val_loss: 0.6608
Epoch 2/10
141/141 - 1s - 8ms/step - accuracy: 0.6504 - loss: 0.6239 - val_accuracy: 0.6760 - val_loss: 0.6061
Epoch 3/10
141/141 - 1s - 7ms/step - accuracy: 0.6920 - loss: 0.5794 - val_accuracy: 0.6860 - val_loss: 0.5899
Epoch 4/10
141/141 - 1s - 7ms/step - accuracy: 0.7134 - loss: 0.5540 - val_accuracy: 0.6930 - val_loss: 0.5748
Epoch 5/10
141/141 - 1s - 8ms/step - accuracy: 0.7282 - loss: 0.5324 - val_accuracy: 0.7100 - val_loss: 0.5650
Epoch 6/10
141/141 - 1s - 7ms/step - accuracy: 0.7408 - loss: 0.5104 - val_accuracy: 0.7120 - val_loss: 0.5571
Epoch 7/10
141/141 - 1s - 7ms/step - accuracy: 0.7577 - loss: 0.4898 - val_accuracy: 0.7120 - val_loss: 0.5636
Epoch 8/10
141/141 - 1s - 9ms/step - accuracy: 0.7759 - loss: 0.4637 - val_accuracy: 0.7320 - val_loss: 0.5385
Epoch 9/10
141/141 - 1s - 7ms/step - accuracy: 0.7950 - loss: 0.4360 - val_accuracy: 0.7400 - val_loss: 0.5435
Epoch 10/10
141/141 - 1s - 7ms/step - accuracy: 0.8122 - loss: 0.4101 - val_accuracy: 0.7450 - val_loss: 0.5395

Test accuracy: 0.7420
Predicted: ['cat' 'cat' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog' 'cat' 'cat']
Actual:    ['cat' 'cat' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog' 'cat']
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
