import numpy as np
import matplotlib.pyplot as plt
from tensorflow import keras

data = np.sin(np.arange(0, 100, 0.1))
window = 10

X, y = [], []
for i in range(len(data) - window):
    X.append(data[i:i + window])
    y.append(data[i + window])
X = np.array(X).reshape(-1, window, 1)
y = np.array(y)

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
