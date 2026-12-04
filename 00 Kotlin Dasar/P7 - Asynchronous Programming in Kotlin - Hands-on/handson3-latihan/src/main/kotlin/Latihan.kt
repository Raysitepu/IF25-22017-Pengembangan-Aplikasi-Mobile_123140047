import kotlinx.coroutines.*

class DownloadManager(private val scope: CoroutineScope) {
    fun downloadFile(name: String, durationMs: Long): Job = scope.launch {
        delay(durationMs)
        println("$name selesai di-download")
    }
}

fun main() = runBlocking {
    val parentJob = Job(coroutineContext[Job])
    val scope = CoroutineScope(coroutineContext + parentJob)
    val manager = DownloadManager(scope)
    manager.downloadFile("foto.jpg", 1000)
    manager.downloadFile("video.mp4", 3000)
    manager.downloadFile("dokumen.pdf", 1500)
    delay(1200) // Hanya foto.jpg yang selesai sebelum pembatalan.
    println("Membatalkan sisa download...")
    parentJob.cancelAndJoin()
    delay(2000)
    println("Selesai.")
}
