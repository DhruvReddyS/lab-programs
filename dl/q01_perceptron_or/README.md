# Q1: Perceptron Learning for OR Gate Logic

**Aim:** A single perceptron learns the OR truth table. Weights start at 0 and are updated with w = w + lr × error × x until every input is classified correctly.

## Code

### perceptron_or.py  (notebook: [perceptron_or.ipynb](perceptron_or.ipynb))
```python
import numpy as np

X = np.array([[0, 0], [0, 1], [1, 0], [1, 1]])
y = np.array([0, 1, 1, 1])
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

print("\nOR gate results:")
for xi in X:
    output = 1 if np.dot(xi, w) + b >= 0 else 0
    print(f"{xi[0]} OR {xi[1]} = {output}")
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

3. Click New, then Python 3 (ipykernel). Paste the full code into the first cell. Or open perceptron_or.ipynb from this repo directly.

4. Run the cell with Shift+Enter

## Output
```text
Epoch 1: weights = [0.  0.1], bias = 0.00, errors = 2
Epoch 2: weights = [0.1 0.1], bias = 0.00, errors = 2
Epoch 3: weights = [0.1 0.1], bias = -0.10, errors = 1
Epoch 4: weights = [0.1 0.1], bias = -0.10, errors = 0

OR gate results:
0 OR 0 = 0
0 OR 1 = 1
1 OR 0 = 1
1 OR 1 = 1
```

## Troubleshooting
- **ModuleNotFoundError: No module named 'numpy'**: Run pip install numpy matplotlib in Anaconda Prompt, then restart the kernel.
