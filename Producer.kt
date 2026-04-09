class Producer(private val itemsToProduce: Int, private val manager: Manager, private val id: Int) : Runnable {
    init {
        println("Виробник $id створений. Квота: $itemsToProduce")
    }

    override fun run() {
        for (i in 0 until itemsToProduce) {
            try {
                manager.emptySlots.acquire()
                manager.access.acquire()

                val item = "P${id}_item_$i"
                manager.storage.add(item)
                println("Producer $id added: $item")

                manager.access.release()
                manager.fullSlots.release()
            } catch (e: InterruptedException) {
                Thread.currentThread().interrupt()
            }
        }
        manager.done.release()
    }
}