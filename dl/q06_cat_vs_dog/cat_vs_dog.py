import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.cifar10.load_data()
y_train = y_train.flatten()
y_test = y_test.flatten()

# cat = 3, dog = 5
x_train = x_train[(y_train == 3) | (y_train == 5)] / 255
y_train = (y_train[(y_train == 3) | (y_train == 5)] == 5).astype(int)
x_test = x_test[(y_test == 3) | (y_test == 5)] / 255
y_test = (y_test[(y_test == 3) | (y_test == 5)] == 5).astype(int)

model = keras.Sequential([
    keras.Input(shape=(32, 32, 3)),
    keras.layers.Conv2D(32, (3, 3), activation="relu"),
    keras.layers.MaxPooling2D((2, 2)),
    keras.layers.Flatten(),
    keras.layers.Dense(64, activation="relu"),
    keras.layers.Dense(1, activation="sigmoid")
])

model.compile(optimizer="adam", loss="binary_crossentropy", metrics=["accuracy"])
h = model.fit(x_train, y_train, epochs=5, batch_size=64)

loss, acc = model.evaluate(x_test, y_test)
print("Loss:", loss, "Accuracy:", acc)

pred = model.predict(x_test[:10])
print("Predicted:", pred.flatten().round().astype(int))
print("Actual:", y_test[:10])
print("0 = cat, 1 = dog")

plt.plot(h.history["accuracy"], label="Accuracy")
plt.plot(h.history["loss"], label="Loss")
plt.legend()
plt.show()
