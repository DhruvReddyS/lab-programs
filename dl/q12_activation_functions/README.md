# Q12: Program on Activation Function (ReLU, Tanh, Softmax, Sigmoid)

**Aim:** ReLU, Tanh, Softmax and Sigmoid are written with NumPy, applied to sample inputs and plotted.

## Code

Download: [activation.ipynb](activation.ipynb)

```python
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
```

## Output
```text
Input: [-3 -2 -1  0  1  2  3]
ReLU: [0 0 0 0 1 2 3]
Tanh: [-0.99505475 -0.96402758 -0.76159416  0.          0.76159416  0.96402758
  0.99505475]
Sigmoid: [0.04742587 0.11920292 0.26894142 0.5        0.73105858 0.88079708
 0.95257413]
Softmax: [0.0015683  0.00426308 0.01158826 0.03150015 0.0856263  0.2327564
 0.6326975 ]
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run %pip install numpy matplotlib in a cell, then Kernel, Restart Kernel.
