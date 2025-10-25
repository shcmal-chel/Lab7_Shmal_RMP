package transport

class Horse (
    name: String = "Белогривый мустанг",
    speed: Int = 30,
    capacity: Int = 2
) : Transport(name,speed,capacity){
    override fun describe() {
        println("$name, бежит со скоростью: $speed, вместимость: $capacity")
    }

    override fun move() {
        println("$name скачет по равнинам")
    }

    override fun specialAbility() {
        println("$name может ускориться в бою")
    }
}