# Q6: Implement Object recognition for (cat vs dog dataset)

**Aim:** A CNN learns to tell cats from dogs using the cat and dog photos of the CIFAR-10 dataset (10,000 training images), then predicts on test images.

## Code

### cat_vs_dog.py  (notebook: [cat_vs_dog.ipynb](cat_vs_dog.ipynb))
```python
import numpy as np
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.cifar10.load_data()
y_train, y_test = y_train.flatten(), y_test.flatten()

train = (y_train == 3) | (y_train == 5)
test = (y_test == 3) | (y_test == 5)
x_train, y_train = x_train[train].astype("float32") / 255, (y_train[train] == 5).astype(int)
x_test, y_test = x_test[test].astype("float32") / 255, (y_test[test] == 5).astype(int)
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

## How to run (Anaconda, Jupyter Notebook)

1. Open Anaconda Navigator and click Launch under Jupyter Notebook. It opens in the browser. (Or type jupyter notebook in Anaconda Prompt.)

2. Click New, then Python 3 (ipykernel) to create a new notebook

3. One time only: in the first cell run this to install TensorFlow (Shift+Enter). When it finishes, click Kernel, then Restart Kernel. Skip this if import tensorflow already works.

```python
%pip install tensorflow
```

4. Paste the full code into a new cell and press Shift+Enter to run it. Or download cat_vs_dog.ipynb above and open it from the Jupyter file list.

   - The first run downloads the dataset, so the PC needs internet once.
   - Training prints one line per epoch; wait until the last lines appear.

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
141/141 - 1s - 10ms/step - accuracy: 0.5889 - loss: 0.6655 - val_accuracy: 0.6250 - val_loss: 0.6463
Epoch 2/10
141/141 - 1s - 7ms/step - accuracy: 0.6618 - loss: 0.6121 - val_accuracy: 0.6630 - val_loss: 0.6084
Epoch 3/10
141/141 - 1s - 7ms/step - accuracy: 0.6924 - loss: 0.5747 - val_accuracy: 0.6920 - val_loss: 0.5812
Epoch 4/10
141/141 - 1s - 8ms/step - accuracy: 0.7181 - loss: 0.5482 - val_accuracy: 0.7050 - val_loss: 0.5700
Epoch 5/10
141/141 - 1s - 9ms/step - accuracy: 0.7358 - loss: 0.5277 - val_accuracy: 0.7360 - val_loss: 0.5557
Epoch 6/10
141/141 - 1s - 10ms/step - accuracy: 0.7526 - loss: 0.5073 - val_accuracy: 0.7350 - val_loss: 0.5430
Epoch 7/10
141/141 - 1s - 7ms/step - accuracy: 0.7668 - loss: 0.4844 - val_accuracy: 0.7270 - val_loss: 0.5411
Epoch 8/10
141/141 - 1s - 8ms/step - accuracy: 0.7818 - loss: 0.4584 - val_accuracy: 0.7210 - val_loss: 0.5496
Epoch 9/10
141/141 - 1s - 8ms/step - accuracy: 0.7984 - loss: 0.4322 - val_accuracy: 0.7320 - val_loss: 0.5419
Epoch 10/10
141/141 - 1s - 7ms/step - accuracy: 0.8139 - loss: 0.4080 - val_accuracy: 0.7300 - val_loss: 0.5472

Test accuracy: 0.7335
Predicted: ['cat' 'cat' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog']
Actual:    ['cat' 'cat' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog' 'dog' 'cat']
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
