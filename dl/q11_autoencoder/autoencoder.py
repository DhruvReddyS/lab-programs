import matplotlib.pyplot as plt
from tensorflow import keras

(x_train, y_train), (x_test, y_test) = keras.datasets.mnist.load_data()

x_train = x_train.reshape(-1, 784) / 255
x_test = x_test.reshape(-1, 784) / 255

model = keras.Sequential([
    keras.Input(shape=(784,)),                     # Input
    keras.layers.Dense(32, activation="relu"),      # Encoder
    keras.layers.Dense(784, activation="sigmoid")   # Decoder
])

model.compile(optimizer="adam", loss="binary_crossentropy")
model.fit(x_train, x_train, epochs=5, batch_size=256)

pred = model.predict(x_test[:1])

plt.subplot(121)
plt.imshow(x_test[0].reshape(28, 28), cmap="gray")
plt.title("Original")

plt.subplot(122)
plt.imshow(pred[0].reshape(28, 28), cmap="gray")
plt.title("Reconstructed")

plt.show()
