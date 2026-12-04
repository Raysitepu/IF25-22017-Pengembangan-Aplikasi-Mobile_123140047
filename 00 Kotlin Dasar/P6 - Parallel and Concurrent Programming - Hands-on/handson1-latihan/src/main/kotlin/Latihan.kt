import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread

class Counter {
    private val c = AtomicInteger(0)
    fun increment() { c.incrementAndGet() }
    fun value(): Int = c.get()
}

fun main() {
    val counter = Counter()
    val iterasi = 100_000
    val t1 = thread { repeat(iterasi) { counter.increment() } }
    val t2 = thread { repeat(iterasi) { counter.increment() } }
    t1.join()
    t2.join()
    println("Hasil akhir: ${counter.value()} (seharusnya ${iterasi * 2})")
}
