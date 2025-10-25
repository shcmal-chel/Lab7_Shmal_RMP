package transport

fun main() {
    val transports: List<Transport> = listOf(
        Horse(),Dragon(),Boat(),Teleport()
    )
    for (transport in transports) {
        transport.describe()
        transport.move()
        transport.specialAbility()
        println()
    }
}