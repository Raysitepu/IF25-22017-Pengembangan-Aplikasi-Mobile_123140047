import kotlinx.coroutines.*

suspend fun checkOrderStatus(orderId: String): String {
    delay(2000)
    return "Order $orderId: SHIPPED"
}

fun main() = runBlocking {
    println("Menunggu status pesanan...")
    println(checkOrderStatus("A100"))
}
