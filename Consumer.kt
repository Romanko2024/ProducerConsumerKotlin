class Consumer(private val itemsToConsume: Int, private val manager: Manager, private val id: Int) : Runnable {
    init {
        println("Споживач $id створений. Квота: $itemsToConsume")
    }

    override fun run() {
        for (i in 0 until itemsToConsume) {
            try {
                manager.fullSlots.acquire()
                manager.access.acquire()

                val item = manager.storage.removeAt(0)
                println("Consumer $id took: $item")

                manager.access.release()
                manager.emptySlots.release()
            } catch (e: InterruptedException) {
                Thread.currentThread().interrupt()
            }
        }
        manager.done.release()
    }
}