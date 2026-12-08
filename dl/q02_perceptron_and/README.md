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
lr = 1

for epoch in range(10):
    errors = 0
    for i in range(len(X)):
        out = 1 if np.dot(X[i], w) + b >= 0 else 0  # np.dot(X[i], w) = X[i][0]*w[0] + X[i][1]*w[1]
        error = y[i] - out
        w = w + lr * error * X[i]
        b = b + lr * error
        errors = errors + abs(error)
    print("Epoch", epoch + 1, "weights:", w, "bias:", b, "errors:", errors)
    if errors == 0:
        break

print("AND gate:")
for x in X:
    out = 1 if np.dot(x, w) + b >= 0 else 0
    print(x[0], "AND", x[1], "=", out)
```

## Output
```text
Epoch 1 weights: [1. 1.] bias: 0 errors: 2
Epoch 2 weights: [2. 1.] bias: -1 errors: 3
Epoch 3 weights: [2. 1.] bias: -2 errors: 3
Epoch 4 weights: [2. 2.] bias: -2 errors: 2
Epoch 5 weights: [2. 1.] bias: -3 errors: 1
Epoch 6 weights: [2. 1.] bias: -3 errors: 0
AND gate:
0 AND 0 = 0
0 AND 1 = 0
1 AND 0 = 0
1 AND 1 = 1
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run %pip install numpy matplotlib in a cell, then Kernel, Restart Kernel.
