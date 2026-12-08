# Q8: Time Series Data Prediction using RNN (Recurrent Neural Network)

**Aim:** A SimpleRNN looks at the last 10 values of a sine wave and predicts the next value.

## Code

Download: [rnn_time_series.ipynb](rnn_time_series.ipynb)

```python
import numpy as np
import matplotlib.pyplot as plt
from tensorflow import keras

data = np.sin(np.arange(0, 100, 0.1))
window = 10

X = np.array([data[i:i + window] for i in range(len(data) - window)]).reshape(-1, window, 1)
y = data[window:]

split = int(len(X) * 0.8)
x_train, x_test = X[:split], X[split:]
y_train, y_test = y[:split], y[split:]

model = keras.Sequential([
    keras.Input(shape=(window, 1)),
    keras.layers.SimpleRNN(32),
    keras.layers.Dense(1),
])
model.compile(optimizer="adam", loss="mse")
model.summary()

model.fit(x_train, y_train, epochs=10, batch_size=32, verbose=2)

pred = model.predict(x_test, verbose=0).flatten()
print(f"\nTest MSE: {np.mean((pred - y_test) ** 2):.6f}")
print("Actual    Predicted")
for a, p in zip(y_test[:10], pred[:10]):
    print(f"{a:8.4f}  {p:8.4f}")

plt.plot(y_test, label="Actual")
plt.plot(pred, label="Predicted", linestyle="--")
plt.title("Time Series Prediction using RNN")
plt.legend()
plt.show()
```

## Output
```text
Model: "sequential"
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━━━━━━━━━━┳━━━━━━━━━━━━━━━┓
┃ Layer (type)                    ┃ Output Shape           ┃       Param # ┃
┡━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━━━━━━━━━━╇━━━━━━━━━━━━━━━┩
│ simple_rnn (SimpleRNN)          │ (None, 32)             │         1,088 │
├─────────────────────────────────┼────────────────────────┼───────────────┤
│ dense (Dense)                   │ (None, 1)              │            33 │
└─────────────────────────────────┴────────────────────────┴───────────────┘
 Total params: 1,121 (4.38 KB)
 Trainable params: 1,121 (4.38 KB)
 Non-trainable params: 0 (0.00 B)
Epoch 1/10
25/25 - 0s - 13ms/step - loss: 0.0227
Epoch 2/10
25/25 - 0s - 1ms/step - loss: 0.0046
Epoch 3/10
25/25 - 0s - 1ms/step - loss: 0.0022
Epoch 4/10
25/25 - 0s - 995us/step - loss: 0.0016
Epoch 5/10
25/25 - 0s - 881us/step - loss: 0.0011
Epoch 6/10
25/25 - 0s - 875us/step - loss: 8.6176e-04
Epoch 7/10
25/25 - 0s - 868us/step - loss: 6.5822e-04
Epoch 8/10
25/25 - 0s - 844us/step - loss: 4.7619e-04
Epoch 9/10
25/25 - 0s - 847us/step - loss: 3.1837e-04
Epoch 10/10
25/25 - 0s - 820us/step - loss: 2.1302e-04

Test MSE: 0.000169
Actual    Predicted
 -0.9960   -0.9715
 -0.9821   -0.9590
 -0.9584   -0.9387
 -0.9251   -0.9105
 -0.8826   -0.8742
 -0.8313   -0.8297
 -0.7716   -0.7768
 -0.7043   -0.7154
 -0.6299   -0.6459
 -0.5492   -0.5683
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
