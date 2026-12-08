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

autoencoder.fit(x_train, x_train, epochs=5, batch_size=256, validation_split=0.1, verbose=2)

codes = encoder.predict(x_test[:5], verbose=0)
images = autoencoder.predict(x_test[:5], verbose=0)
print("\nOriginal size :", x_test.shape[1], "values per image")
print("Encoded size  :", codes.shape[1], "values per image")
print("Encoded first image:", codes[0].round(2))

for i in range(5):
    plt.subplot(2, 5, i + 1)
    plt.imshow(x_test[i].reshape(28, 28), cmap="gray")
    plt.axis("off")
    plt.subplot(2, 5, i + 6)
    plt.imshow(images[i].reshape(28, 28), cmap="gray")
    plt.axis("off")
plt.suptitle("Top: original    Bottom: reconstructed")
plt.show()
