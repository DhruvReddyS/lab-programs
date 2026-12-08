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
