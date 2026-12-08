# Q1: Perceptron Learning for OR Gate Logic

**Aim:** A single perceptron learns the OR truth table. Weights start at 0 and are updated with w = w + lr × error × x until every input is classified correctly.

## Code

Download: [perceptron_or.ipynb](perceptron_or.ipynb)

```python
import numpy as np

X = np.array([[0, 0], [0, 1], [1, 0], [1, 1]])
y = np.array([0, 1, 1, 1])
w = np.zeros(2)
b = 0
lr = 0.1

for epoch in range(10):
    for i in range(len(X)):
        out = 1 if np.dot(X[i], w) + b >= 0 else 0
        error = y[i] - out
        w = w + lr * error * X[i]
        b = b + lr * error
    print("Epoch", epoch + 1, "weights:", w, "bias:", b)

print("OR gate:")
for x in X:
    out = 1 if np.dot(x, w) + b >= 0 else 0
    print(x[0], "OR", x[1], "=", out)
```

## Output
```text
Epoch 1 weights: [0.  0.1] bias: 0.0
Epoch 2 weights: [0.1 0.1] bias: 0.0
Epoch 3 weights: [0.1 0.1] bias: -0.1
Epoch 4 weights: [0.1 0.1] bias: -0.1
Epoch 5 weights: [0.1 0.1] bias: -0.1
Epoch 6 weights: [0.1 0.1] bias: -0.1
Epoch 7 weights: [0.1 0.1] bias: -0.1
Epoch 8 weights: [0.1 0.1] bias: -0.1
Epoch 9 weights: [0.1 0.1] bias: -0.1
Epoch 10 weights: [0.1 0.1] bias: -0.1
OR gate:
0 OR 0 = 0
0 OR 1 = 1
1 OR 0 = 1
1 OR 1 = 1
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run %pip install numpy matplotlib in a cell, then Kernel, Restart Kernel.
