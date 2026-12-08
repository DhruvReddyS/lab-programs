# Q10: Text Classification using LSTM - IMDB Dataset

**Aim:** Same as the RNN program, but with an LSTM layer, which remembers long sentences better than a SimpleRNN.

## Code

### lstm_imdb.py  (notebook: [lstm_imdb.ipynb](lstm_imdb.ipynb))
```python
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.imdb.load_data(num_words=10000)
x_train = keras.utils.pad_sequences(x_train, maxlen=200)
x_test = keras.utils.pad_sequences(x_test, maxlen=200)

model = keras.Sequential([
    keras.Input(shape=(200,)),
    keras.layers.Embedding(10000, 32),
    keras.layers.LSTM(32),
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

3. Click New, then Python 3 (ipykernel). Paste the full code into the first cell. Or open lstm_imdb.ipynb from this repo directly.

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
│ lstm (LSTM)                     │ (None, 32)             │         8,320 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense (Dense)                   │ (None, 1)              │            33 │
└─────────────────────────────────┴────────────────────────┴───────────────┘
 Total params: 328,353 (1.25 MB)
 Trainable params: 328,353 (1.25 MB)
 Non-trainable params: 0 (0.00 B)
Epoch 1/3
313/313 - 7s - 24ms/step - accuracy: 0.7682 - loss: 0.4666 - val_accuracy: 0.8530 - val_loss: 0.3580
Epoch 2/3
313/313 - 7s - 22ms/step - accuracy: 0.8957 - loss: 0.2634 - val_accuracy: 0.8472 - val_loss: 0.3603
Epoch 3/3
313/313 - 7s - 23ms/step - accuracy: 0.9215 - loss: 0.2113 - val_accuracy: 0.8692 - val_loss: 0.3311

Test accuracy: 0.8631
Predicted: negative | Actual: negative
Predicted: positive | Actual: positive
Predicted: positive | Actual: positive
Predicted: negative | Actual: negative
Predicted: positive | Actual: positive
Predicted: positive | Actual: positive
Predicted: positive | Actual: positive
Predicted: negative | Actual: negative
Predicted: positive | Actual: negative
Predicted: positive | Actual: positive
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run pip install tensorflow in Anaconda Prompt, then in Jupyter click Kernel, Restart and run the cell again. Or run %pip install tensorflow in a cell.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
