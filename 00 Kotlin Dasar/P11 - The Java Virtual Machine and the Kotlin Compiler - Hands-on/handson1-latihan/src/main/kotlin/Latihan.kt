// JVM menghapus parameter tipe generik saat runtime (type erasure).
// inline menyalin kode ke lokasi pemanggilan; reified mempertahankan tipe
// konkret pada lokasi itu sehingga pemeriksaan `is T` dapat dikompilasi.
inline fun <reified T> isType(value: Any): Boolean = value is T

fun main() {
    println(isType<String>("Hello"))
    println(isType<Int>("Hello"))
    println(isType<String>(123))
}
