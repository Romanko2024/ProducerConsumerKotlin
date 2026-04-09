import java.util.concurrent.Semaphore

class Manager(storageSize: Int) {
    val access = Semaphore(1)
    val emptySlots = Semaphore(storageSize)
    val fullSlots = Semaphore(0)
    val done = Semaphore(0)

    val storage = mutableListOf<String>()
}