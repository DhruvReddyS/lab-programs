# Q12: Program on Activation Function (ReLU, Tanh, Softmax, Sigmoid)

**Aim:** ReLU, Tanh, Softmax and Sigmoid are written with NumPy, applied to sample inputs and plotted.

## Code

### activation.py  (notebook: [activation.ipynb](activation.ipynb))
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
```

## How to run (Anaconda, Jupyter Notebook)

1. Open Anaconda Navigator and click Launch under Jupyter Notebook. It opens in the browser. (Or type jupyter notebook in Anaconda Prompt.)

2. Click New, then Python 3 (ipykernel) to create a new notebook

3. Paste the full code into a new cell and press Shift+Enter to run it. Or download activation.ipynb above and open it from the Jupyter file list.

   - The graph appears right below the cell.

## Output
```text
Input   : [-3 -2 -1  0  1  2  3]
ReLU    : [0 0 0 0 1 2 3]
Tanh    : [-0.9951 -0.964  -0.7616  0.      0.7616  0.964   0.9951]
Sigmoid : [0.0474 0.1192 0.2689 0.5    0.7311 0.8808 0.9526]
Softmax : [0.0016 0.0043 0.0116 0.0315 0.0856 0.2328 0.6327]
Softmax sum: 1.0
```

![Output graph](output.png)

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run %pip install numpy matplotlib in a cell, then Kernel, Restart Kernel.
