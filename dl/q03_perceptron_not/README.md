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
lr = 0.1

for epoch in range(10):
    for i in range(len(X)):
        out = 1 if X[i] * w + b >= 0 else 0
        error = y[i] - out
        w = w + lr * error * X[i]
        b = b + lr * error
    print("Epoch", epoch + 1, "weight:", w, "bias:", b)

print("NOT gate:")
for x in X:
    out = 1 if x * w + b >= 0 else 0
    print("NOT", x, "=", out)
```

## Output
```text
Epoch 1 weight: -0.1 bias: -0.1
Epoch 2 weight: -0.1 bias: 0.0
Epoch 3 weight: -0.1 bias: 0.0
Epoch 4 weight: -0.1 bias: 0.0
Epoch 5 weight: -0.1 bias: 0.0
Epoch 6 weight: -0.1 bias: 0.0
Epoch 7 weight: -0.1 bias: 0.0
Epoch 8 weight: -0.1 bias: 0.0
Epoch 9 weight: -0.1 bias: 0.0
Epoch 10 weight: -0.1 bias: 0.0
NOT gate:
NOT 0 = 1
NOT 1 = 0
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run %pip install numpy matplotlib in a cell, then Kernel, Restart Kernel.
