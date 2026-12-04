import java.util.Properties

fun main() {
    val properties = Properties()
    val inputStream = object {}.javaClass.classLoader.getResourceAsStream("app.properties")
        ?: error("Resource app.properties tidak ditemukan pada classpath")
    inputStream.use { properties.load(it) }
    println("Nama aplikasi: ${properties.getProperty("app.name")}")
    println("Versi: ${properties.getProperty("app.version")}")
}
