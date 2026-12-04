// Hands-on 1: Higher-Order Function
// Tugas: Lengkapi fungsi `calculate` yang menerima dua angka dan sebuah
// fungsi `operation` (Int, Int) -> Int, lalu jalankan `operation` terhadap
// kedua angka tersebut. Panggil `calculate` dengan beberapa lambda berbeda
// (tambah, kurang, kali) tanpa mengubah signature-nya.

fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    // Langkah 1: Panggil `operation` dengan a dan b, lalu kembalikan hasilnya
    return operation(a, b)
}

fun main() {
    // Langkah 2: Panggil calculate(10, 4, ...) dengan lambda penjumlahan -> harus mencetak 14
    // Langkah 3: Panggil calculate(10, 4, ...) dengan lambda pengurangan -> harus mencetak 6
    // Langkah 4: Panggil calculate(10, 4, ...) dengan lambda perkalian -> harus mencetak 40

    val tambah = calculate(10, 4) { x, y -> x + y }
    println("Tambah: $tambah")

    println("Kurang: ${calculate(10, 4) { x, y -> x - y }}")
    println("Kali: ${calculate(10, 4) { x, y -> x * y }}")
}
