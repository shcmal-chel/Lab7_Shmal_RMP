package transport

class Teleport (
    name: String = "Телепорт",
    speed: Int = 10000,
    capacity: Int = 1
) : Transport(name,speed,capacity){
    override fun describe() {
        println("$name, переносит со скоростью: $speed, вместимость: $capacity")
    }

    override fun move() {
        println("$name мгновенно перемещается в другое место")
    }

    override fun specialAbility() {
        println("$name нужна мана для активации, мгновенное перемещение")
    }
}