import kotlinx.coroutines.*

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800)
    return listOf("Post 1", "Post 2", "Post 3")
}

fun main() = runBlocking {
    val start = System.nanoTime()
    val profile = async { fetchUserProfile("1") }
    val posts = async { fetchUserPosts("1") }
    println(profile.await())
    println(posts.await())
    println("Waktu: ${(System.nanoTime() - start) / 1_000_000}ms")
}
