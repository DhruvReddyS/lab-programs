# Q2: Perceptron Learning for AND Gate Logic

**Aim:** Same perceptron rule as OR, trained on the AND truth table (output is 1 only when both inputs are 1).

## Code

Download: [perceptron_and.ipynb](perceptron_and.ipynb)

```python
import numpy as np

X = np.array([[0, 0], [0, 1], [1, 0], [1, 1]])
y = np.array([0, 0, 0, 1])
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

print("AND gate:")
for x in X:
    out = 1 if np.dot(x, w) + b >= 0 else 0
    print(x[0], "AND", x[1], "=", out)
```

## Output
```text
Epoch 1 weights: [0.1 0.1] bias: 0.0
Epoch 2 weights: [0.2 0.1] bias: -0.1
Epoch 3 weights: [0.2 0.1] bias: -0.20000000000000004
Epoch 4 weights: [0.2 0.1] bias: -0.20000000000000004
Epoch 5 weights: [0.2 0.1] bias: -0.20000000000000004
Epoch 6 weights: [0.2 0.1] bias: -0.20000000000000004
Epoch 7 weights: [0.2 0.1] bias: -0.20000000000000004
Epoch 8 weights: [0.2 0.1] bias: -0.20000000000000004
Epoch 9 weights: [0.2 0.1] bias: -0.20000000000000004
Epoch 10 weights: [0.2 0.1] bias: -0.20000000000000004
AND gate:
0 AND 0 = 0
0 AND 1 = 0
1 AND 0 = 0
1 AND 1 = 1
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run %pip install numpy matplotlib in a cell, then Kernel, Restart Kernel.
