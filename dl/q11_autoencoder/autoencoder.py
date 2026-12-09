import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, _), (x_test, _) = keras.datasets.mnist.load_data()
x_train = x_train.reshape(-1, 784).astype("float32") / 255
x_test = x_test.reshape(-1, 784).astype("float32") / 255

inputs = keras.Input(shape=(784,))
encoded = keras.layers.Dense(32, activation="relu")(inputs)
decoded = keras.layers.Dense(784, activation="sigmoid")(encoded)

autoencoder = keras.Model(inputs, decoded)
encoder = keras.Model(inputs, encoded)
autoencoder.compile(optimizer="adam", loss="binary_crossentropy")
autoencoder.summary()

autoencoder.fit(x_train, x_train, epochs=5, batch_size=256)

codes = encoder.predict(x_test[:1])
images = autoencoder.predict(x_test[:1])
print("Original size:", x_test.shape[1])
print("Encoded size:", codes.shape[1])
print("Encoded image:", codes[0])

plt.subplot(1, 2, 1)
plt.imshow(x_test[0].reshape(28, 28), cmap="gray")
plt.title("Original")
plt.subplot(1, 2, 2)
plt.imshow(images[0].reshape(28, 28), cmap="gray")
plt.title("Reconstructed")
plt.show()
