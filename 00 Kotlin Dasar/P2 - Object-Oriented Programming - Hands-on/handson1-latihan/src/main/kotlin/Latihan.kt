open class Vehicle(val name: String, val maxSpeed: Int) {
    open fun describe(): String = "$name dapat melaju hingga $maxSpeed km/h"
}

class Car(name: String, val numberOfDoors: Int) : Vehicle(name, maxSpeed = 180) {
    override fun describe(): String = "${super.describe()} dan punya $numberOfDoors pintu"
}

class Motorcycle(name: String, val hasSidecar: Boolean) : Vehicle(name, maxSpeed = 220) {
    override fun describe(): String =
        "${super.describe()} (${if (hasSidecar) "dengan" else "tanpa"} sidecar)"
}

fun main() {
    val vehicles = listOf<Vehicle>(Car("Toyota", 4), Motorcycle("Ninja", false))
    vehicles.forEach { println(it.describe()) }
}
