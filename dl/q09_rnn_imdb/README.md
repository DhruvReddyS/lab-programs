# Q9: Text Classification using RNN - IMDB Dataset

**Aim:** Movie reviews are converted to word sequences, and an Embedding + SimpleRNN model classifies each review as positive or negative.

## Code

### rnn_imdb.py  (notebook: [rnn_imdb.ipynb](rnn_imdb.ipynb))
```python
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.imdb.load_data(num_words=10000)
x_train = keras.utils.pad_sequences(x_train, maxlen=200)
x_test = keras.utils.pad_sequences(x_test, maxlen=200)

model = keras.Sequential([
    keras.Input(shape=(200,)),
    keras.layers.Embedding(10000, 32),
    keras.layers.SimpleRNN(32),
    keras.layers.Dense(1, activation="sigmoid"),
])
model.compile(optimizer="adam", loss="binary_crossentropy", metrics=["accuracy"])
model.summary()

model.fit(x_train, y_train, epochs=3, batch_size=64, validation_split=0.2, verbose=2)

loss, acc = model.evaluate(x_test, y_test, verbose=0)
print(f"\nTest accuracy: {acc:.4f}")

pred = model.predict(x_test[:10], verbose=0)
for p, label in zip(pred, y_test[:10]):
    print("Predicted:", "positive" if p[0] > 0.5 else "negative", "| Actual:", "positive" if label == 1 else "negative")
```

## How to run (Anaconda, Jupyter Notebook)

1. One-time setup: open Anaconda Prompt (on Ubuntu, a terminal where conda is active) and install TensorFlow. NumPy and Matplotlib come with Anaconda. Skip this if import tensorflow already works.

```bash
pip install tensorflow
```

2. Start Jupyter Notebook; it opens in the browser

```bash
jupyter notebook
```

3. Click New, then Python 3 (ipykernel). Paste the full code into the first cell. Or open rnn_imdb.ipynb from this repo directly.

4. Run the cell with Shift+Enter

   - The first run downloads the dataset, so the PC needs internet once.
   - Training prints one line per epoch; wait until the last lines appear.

## Output
```text

Model: "sequential"
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━┓
┃ Layer (type)                    ┃ Output Shape           ┃       Param # ┃
┡━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━┩
│ embedding (Embedding)           │ (None, 200, 32)        │       320,000 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ simple_rnn (SimpleRNN)          │ (None, 32)             │         2,080 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense (Dense)                   │ (None, 1)              │            33 │
└─────────────────────────────────┴────────────────────────┴───────────────┘
 Total params: 322,113 (1.23 MB)
 Trainable params: 322,113 (1.23 MB)
 Non-trainable params: 0 (0.00 B)
Epoch 1/3
313/313 - 4s - 12ms/step - accuracy: 0.6254 - loss: 0.6279 - val_accuracy: 0.7528 - val_loss: 0.5012
Epoch 2/3
313/313 - 3s - 11ms/step - accuracy: 0.8193 - loss: 0.4095 - val_accuracy: 0.7710 - val_loss: 0.4829
Epoch 3/3
313/313 - 3s - 11ms/step - accuracy: 0.8996 - loss: 0.2557 - val_accuracy: 0.8132 - val_loss: 0.4861

Test accuracy: 0.8171
Predicted: negative | Actual: negative
Predicted: positive | Actual: positive
Predicted: positive | Actual: positive
Predicted: positive | Actual: negative
Predicted: positive | Actual: positive
Predicted: positive | Actual: positive
Predicted: negative | Actual: positive
Predicted: negative | Actual: negative
Predicted: positive | Actual: negative
Predicted: positive | Actual: positive
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run pip install tensorflow in Anaconda Prompt, then in Jupyter click Kernel, Restart and run the cell again. Or run %pip install tensorflow in a cell.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
