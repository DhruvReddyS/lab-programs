# Q3: Perceptron Learning for NOT Gate Logic

**Aim:** A perceptron with one input learns the NOT gate (output is the opposite of the input).

## Code

### perceptron_not.py  (notebook: [perceptron_not.ipynb](perceptron_not.ipynb))
```python
import numpy as np

X = np.array([[0], [1]])
y = np.array([1, 0])
w = np.zeros(1)
b = 0.0
lr = 0.1

for epoch in range(1, 21):
    errors = 0
    for xi, target in zip(X, y):
        output = 1 if np.dot(xi, w) + b >= 0 else 0
        error = target - output
        w += lr * error * xi
        b += lr * error
        errors += abs(error)
    print(f"Epoch {epoch}: weight = {w.round(2)}, bias = {b:.2f}, errors = {errors}")
    if errors == 0:
        break

print("\nNOT gate results:")
for xi in X:
    output = 1 if np.dot(xi, w) + b >= 0 else 0
    print(f"NOT {xi[0]} = {output}")
```

## How to run (Anaconda, Jupyter Notebook)

1. Open Anaconda Navigator and click Launch under Jupyter Notebook. It opens in the browser. (Or type jupyter notebook in Anaconda Prompt.)

2. Click New, then Python 3 (ipykernel) to create a new notebook

3. Paste the full code into a new cell and press Shift+Enter to run it. Or download perceptron_not.ipynb above and open it from the Jupyter file list.

## Output
```text
Epoch 1: weight = [-0.1], bias = -0.10, errors = 1
Epoch 2: weight = [-0.1], bias = 0.00, errors = 1
Epoch 3: weight = [-0.1], bias = 0.00, errors = 0

NOT gate results:
NOT 0 = 1
NOT 1 = 0
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run %pip install numpy matplotlib in a cell, then Kernel, Restart Kernel.
