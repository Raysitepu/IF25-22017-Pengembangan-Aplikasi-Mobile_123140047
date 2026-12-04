fun factorialBiasa(n: Long, acc: Long = 1): Long {
    if (n <= 1) return acc
    return factorialBiasa(n - 1, acc * n)
}

// Pemanggilan rekursif menjadi operasi terakhir, sehingga compiler dapat
// mengubahnya menjadi loop. Overflow Long tetap mungkin untuk n > 20.
tailrec fun factorialTailrec(n: Long, acc: Long = 1): Long {
    if (n <= 1) return acc
    return factorialTailrec(n - 1, acc * n)
}

fun main() {
    println("factorialBiasa(20) = ${factorialBiasa(20)}")
    println("factorialTailrec(20) = ${factorialTailrec(20)}")
    try {
        println("factorialBiasa(100000) = ${factorialBiasa(100000)}")
    } catch (e: StackOverflowError) {
        println("factorialBiasa(100000) -> StackOverflowError!")
    }
    println("factorialTailrec(100000) = ${factorialTailrec(100000)} (tidak overflow stack)")
}
