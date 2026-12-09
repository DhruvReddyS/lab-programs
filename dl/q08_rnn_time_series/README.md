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

model.fit(x_train, y_train, epochs=10, batch_size=32)

pred = model.predict(x_test).flatten()
print("Test MSE:", np.mean((pred - y_test) ** 2))
print("Actual:   ", y_test[:5])
print("Predicted:", pred[:5])

plt.plot(y_test, label="Actual")
plt.plot(pred, label="Predicted")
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
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 6ms/step - loss: 0.1586
Epoch 2/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1000us/step - loss: 0.0102
Epoch 3/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 957us/step - loss: 0.0028
Epoch 4/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 0.0019
Epoch 5/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 845us/step - loss: 0.0014
Epoch 6/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 779us/step - loss: 0.0010
Epoch 7/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 770us/step - loss: 7.4039e-04
Epoch 8/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 748us/step - loss: 5.1777e-04
Epoch 9/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 753us/step - loss: 3.5472e-04
Epoch 10/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 702us/step - loss: 2.3978e-04
7/7 ━━━━━━━━━━━━━━━━━━━━ 0s 5ms/step
Test MSE: 0.00018757664907039905
Actual:    [-0.99600761 -0.98211976 -0.95841889 -0.92514181 -0.88262103]
Predicted: [-0.9761952  -0.9656475  -0.94686073 -0.919546   -0.88344055]
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
