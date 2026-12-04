import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

data class User(val id: Int, val name: String)
val users = listOf(User(1, "Andi"), User(2, "Budi"), User(3, "Citra"))

private fun escapeJson(value: String): String = buildString {
    for (c in value) {
        append(when (c) {
            '"' -> "\\\""
            '\\' -> "\\\\"
            '\n' -> "\\n"
            '\r' -> "\\r"
            '\t' -> "\\t"
            else -> if (c.code < 32) "\\u%04x".format(c.code) else c.toString()
        })
    }
}

fun usersToJson(users: List<User>): String = users.joinToString(
    prefix = "[", postfix = "]", separator = ","
) { "{\"id\":${it.id},\"name\":\"${escapeJson(it.name)}\"}" }

fun main() {
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)
    server.createContext("/users") { exchange ->
        if (exchange.requestURI.path != "/users") {
            exchange.sendResponseHeaders(404, -1)
            exchange.close()
        } else if (exchange.requestMethod != "GET") {
            exchange.responseHeaders.set("Allow", "GET")
            exchange.sendResponseHeaders(405, -1)
            exchange.close()
        } else {
            val body = usersToJson(users).toByteArray(Charsets.UTF_8)
            exchange.responseHeaders.set("Content-Type", "application/json; charset=utf-8")
            exchange.sendResponseHeaders(200, body.size.toLong())
            exchange.responseBody.use { it.write(body) }
        }
    }

    server.start()
    println("Server berjalan di http://localhost:8080")
    try {
        Thread.sleep(10_000)
    } finally {
        server.stop(0)
        println("Server dihentikan")
    }
}
