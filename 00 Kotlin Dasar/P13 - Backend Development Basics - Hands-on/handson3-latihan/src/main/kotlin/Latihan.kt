import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress

fun main() {
    val server = HttpServer.create(InetSocketAddress("0.0.0.0", 8080), 0)
    server.createContext("/echo") { exchange ->
        if (exchange.requestURI.path != "/echo") {
            exchange.sendResponseHeaders(404, -1)
            exchange.close()
            return@createContext
        }
        if (exchange.requestMethod != "POST") {
            exchange.responseHeaders.set("Allow", "POST")
            exchange.sendResponseHeaders(405, -1)
            exchange.close()
            return@createContext
        }
        val requestBytes = exchange.requestBody.use { it.readBytes() }
        exchange.responseHeaders.set("Content-Type", "application/octet-stream")
        if (requestBytes.isEmpty()) {
            exchange.sendResponseHeaders(200, -1)
            exchange.close()
        } else {
            exchange.sendResponseHeaders(200, requestBytes.size.toLong())
            exchange.responseBody.use { it.write(requestBytes) }
        }
    }
    server.createContext("/") { exchange ->
        val body = "Not Found: ${exchange.requestURI.path}".toByteArray(Charsets.UTF_8)
        exchange.responseHeaders.set("Content-Type", "text/plain; charset=utf-8")
        exchange.sendResponseHeaders(404, body.size.toLong())
        exchange.responseBody.use { it.write(body) }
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
