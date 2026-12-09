# Q8: Time Series Data Prediction using RNN (Recurrent Neural Network)

**Aim:** A SimpleRNN looks at the last 10 values of a sine wave and predicts the next value.

## Code

Download: [rnn_time_series.ipynb](rnn_time_series.ipynb)

```python
import numpy as np
import matplotlib.pyplot as plt
from tensorflow import keras

data = np.sin(np.arange(0, 100, 0.1))

X = []
y = []
for i in range(len(data) - 10):
    X.append(data[i:i + 10])
    y.append(data[i + 10])
X = np.array(X).reshape(-1, 10, 1)
y = np.array(y)

model = keras.Sequential([
    keras.Input(shape=(10, 1)),
    keras.layers.SimpleRNN(32),
    keras.layers.Dense(1)
])

model.compile(optimizer="adam", loss="mse")
model.fit(X[:800], y[:800], epochs=10)

loss = model.evaluate(X[800:], y[800:])
print("Test loss:", loss)

pred = model.predict(X[800:])

plt.plot(y[800:], label="Actual")
plt.plot(pred, label="Predicted")
plt.legend()
plt.show()
```

## Output
```text
Epoch 1/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 0.2585
Epoch 2/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 0.0111
Epoch 3/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 0.0042
Epoch 4/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 0.0027
Epoch 5/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 0.0017
Epoch 6/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 0.0011
Epoch 7/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 7.5465e-04
Epoch 8/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 5.2956e-04
Epoch 9/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 4.0318e-04
Epoch 10/10
25/25 ━━━━━━━━━━━━━━━━━━━━ 0s 1ms/step - loss: 3.3467e-04
6/6 ━━━━━━━━━━━━━━━━━━━━ 0s 17ms/step - loss: 3.0125e-04
Test loss: 0.0003012492961715907
6/6 ━━━━━━━━━━━━━━━━━━━━ 0s 11ms/step
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'tensorflow'**: Run %pip install tensorflow in a cell, then Kernel, Restart Kernel, and run the code cell again.
- **Exception: URL fetch failure / dataset download error**: The first run downloads the dataset and needs internet. Check the connection and run again.
- **Kernel died / kernel restarting**: The PC ran out of memory. Close other notebooks (Kernel, Shut Down) and run again.
- **Training is very slow**: Reduce epochs in model.fit (for example epochs=1) to finish faster; accuracy will be a little lower.
