import numpy as np
import matplotlib.pyplot as plt

def relu(x):
    return np.maximum(0, x)

def tanh(x):
    return np.tanh(x)

def sigmoid(x):
    return 1 / (1 + np.exp(-x))

def softmax(x):
    e = np.exp(x - np.max(x))
    return e / e.sum()


x = np.array([-3, -2, -1, 0, 1, 2, 3])
print("Input:", x)
print("ReLU:", relu(x))
print("Tanh:", tanh(x))
print("Sigmoid:", sigmoid(x))
print("Softmax:", softmax(x))

x = np.linspace(-5, 5, 100)
plt.plot(x, relu(x), label="ReLU")
plt.plot(x, tanh(x), label="Tanh")
plt.plot(x, sigmoid(x), label="Sigmoid")
plt.plot(x, softmax(x), label="Softmax")
plt.legend()
plt.grid()
plt.show()
