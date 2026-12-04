fun gradeOf(nilai: Int): String = when (nilai) {
    in 90..100 -> "A"
    in 80..89 -> "B"
    in 70..79 -> "C"
    in 60..69 -> "D"
    else -> "E"
}

fun main() {
    for (nilai in listOf(95, 82, 71, 60, 45)) {
        println("Nilai $nilai -> Grade ${gradeOf(nilai)}")
    }
}
