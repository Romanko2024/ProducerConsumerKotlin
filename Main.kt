import java.util.Scanner
import java.util.Random

fun main() {
    val scanner = Scanner(System.`in`)
    val random = Random()

    print("Введіть місткість сховища: ")
    val storageSize = scanner.nextInt()
    print("Введіть загальну кількість продукції: ")
    val totalItems = scanner.nextInt()
    print("Введіть кількість виробників: ")
    val producersCount = scanner.nextInt()
    print("Введіть кількість споживачів: ")
    val consumersCount = scanner.nextInt()

    val manager = Manager(storageSize)

    val prodQuotas = distributeQuota(totalItems, producersCount, random)
    val consQuotas = distributeQuota(totalItems, consumersCount, random)

    for (i in 0 until producersCount) {
        Thread(Producer(prodQuotas[i], manager, i)).start()
    }

    for (i in 0 until consumersCount) {
        Thread(Consumer(consQuotas[i], manager, i)).start()
    }

    val totalThreads = producersCount + consumersCount
    repeat(totalThreads) {
        manager.done.acquire()
    }

    println("\nПрограма успішно завершена. Уся продукція оброблена.")
}

fun distributeQuota(total: Int, count: Int, random: Random): IntArray {
    val quotas = IntArray(count)
    var remaining = total

    for (i in 0 until count - 1) {
        val maxForThisThread = remaining - (count - i - 1)
        quotas[i] = if (maxForThisThread <= 1) 1 else random.nextInt(maxForThisThread) + 1
        remaining -= quotas[i]
    }
    quotas[count - 1] = remaining
    return quotas
}