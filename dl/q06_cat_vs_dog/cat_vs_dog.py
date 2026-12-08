import numpy as np
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.cifar10.load_data()
y_train, y_test = y_train.flatten(), y_test.flatten()

train = (y_train == 3) | (y_train == 5)
test = (y_test == 3) | (y_test == 5)
x_train, y_train = x_train[train].astype("float32") / 255, (y_train[train] == 5).astype(int)
x_test, y_test = x_test[test].astype("float32") / 255, (y_test[test] == 5).astype(int)
print("Training images:", len(x_train), "| Test images:", len(x_test))

model = keras.Sequential([
    keras.Input(shape=(32, 32, 3)),
    keras.layers.Conv2D(32, (3, 3), activation="relu"),
    keras.layers.MaxPooling2D((2, 2)),
    keras.layers.Conv2D(64, (3, 3), activation="relu"),
    keras.layers.MaxPooling2D((2, 2)),
    keras.layers.Flatten(),
    keras.layers.Dense(64, activation="relu"),
    keras.layers.Dense(1, activation="sigmoid"),
])
model.compile(optimizer="adam", loss="binary_crossentropy", metrics=["accuracy"])
model.summary()

model.fit(x_train, y_train, epochs=10, batch_size=64, validation_split=0.1, verbose=2)

loss, acc = model.evaluate(x_test, y_test, verbose=0)
print(f"\nTest accuracy: {acc:.4f}")

names = np.array(["cat", "dog"])
pred = (model.predict(x_test[:10], verbose=0).flatten() > 0.5).astype(int)
print("Predicted:", names[pred])
print("Actual:   ", names[y_test[:10]])
