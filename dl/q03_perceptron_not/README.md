# Q3: Perceptron Learning for NOT Gate Logic

**Aim:** A perceptron with one input learns the NOT gate (output is the opposite of the input).

## Code

Download: [perceptron_not.ipynb](perceptron_not.ipynb)

```python
import numpy as np

X = np.array([0, 1])
y = np.array([1, 0])
w = 0
b = 0
lr = 1

for epoch in range(10):
    errors = 0
    for i in range(len(X)):
        out = 1 if np.dot(X[i], w) + b >= 0 else 0  # np.dot(X[i], w) = X[i]*w (only one input)
        error = y[i] - out
        w = w + lr * error * X[i]
        b = b + lr * error
        errors = errors + abs(error)
    print("Epoch", epoch + 1, "weight:", w, "bias:", b, "errors:", errors)
    if errors == 0:
        break

print("NOT gate:")
for x in X:
    out = 1 if np.dot(x, w) + b >= 0 else 0
    print("NOT", x, "=", out)
```

## Output
```text
Epoch 1 weight: -1 bias: -1 errors: 1
Epoch 2 weight: -1 bias: 0 errors: 1
Epoch 3 weight: -1 bias: 0 errors: 0
NOT gate:
NOT 0 = 1
NOT 1 = 0
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run %pip install numpy matplotlib in a cell, then Kernel, Restart Kernel.
