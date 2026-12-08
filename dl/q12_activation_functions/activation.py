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
print("Input   :", x)
print("ReLU    :", relu(x))
print("Tanh    :", tanh(x).round(4))
print("Sigmoid :", sigmoid(x).round(4))
print("Softmax :", softmax(x).round(4))
print("Softmax sum:", softmax(x).sum().round(4))

x = np.linspace(-5, 5, 100)
functions = {"ReLU": relu(x), "Tanh": tanh(x), "Softmax": softmax(x), "Sigmoid": sigmoid(x)}
for i, (name, y) in enumerate(functions.items()):
    plt.subplot(2, 2, i + 1)
    plt.plot(x, y)
    plt.title(name)
    plt.grid(True)
plt.tight_layout()
plt.show()
