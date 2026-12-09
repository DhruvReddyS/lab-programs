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
