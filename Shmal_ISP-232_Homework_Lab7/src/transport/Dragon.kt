package transport

class Dragon (
    name: String = "Партурнакс",
    speed: Int = 150,
    capacity: Int = 3
) : Transport(name,speed,capacity){
    override fun describe() {
        println("$name, летит со скоростью: $speed, вместимость: $capacity")
    }

    override fun move() {
        println("$name летит высоко над землей")
    }

    override fun specialAbility() {
        println("$name дышит огнем и перевозит героя по воздуху")
    }
}