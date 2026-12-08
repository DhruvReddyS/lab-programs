# Q2: Perceptron Learning for AND Gate Logic

**Aim:** Same perceptron rule as OR, trained on the AND truth table (output is 1 only when both inputs are 1).

## Code

### perceptron_and.py  (notebook: [perceptron_and.ipynb](perceptron_and.ipynb))
```python
import numpy as np

X = np.array([[0, 0], [0, 1], [1, 0], [1, 1]])
y = np.array([0, 0, 0, 1])
w = np.zeros(2)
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
    print(f"Epoch {epoch}: weights = {w.round(2)}, bias = {b:.2f}, errors = {errors}")
    if errors == 0:
        break

print("\nAND gate results:")
for xi in X:
    output = 1 if np.dot(xi, w) + b >= 0 else 0
    print(f"{xi[0]} AND {xi[1]} = {output}")
```

## How to run (Anaconda, Jupyter Notebook)

1. One-time setup: open Anaconda Prompt (on Ubuntu, a terminal where conda is active) and install TensorFlow. NumPy and Matplotlib come with Anaconda. Skip this if import tensorflow already works.

```bash
pip install tensorflow
```

2. Start Jupyter Notebook; it opens in the browser

```bash
jupyter notebook
```

3. Click New, then Python 3 (ipykernel). Paste the full code into the first cell. Or open perceptron_and.ipynb from this repo directly.

4. Run the cell with Shift+Enter

## Output
```text
Epoch 1: weights = [0.1 0.1], bias = 0.00, errors = 2
Epoch 2: weights = [0.2 0.1], bias = -0.10, errors = 3
Epoch 3: weights = [0.2 0.1], bias = -0.20, errors = 3
Epoch 4: weights = [0.2 0.1], bias = -0.20, errors = 0

AND gate results:
0 AND 0 = 0
0 AND 1 = 0
1 AND 0 = 0
1 AND 1 = 1
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run pip install numpy matplotlib in Anaconda Prompt, then restart the kernel.
