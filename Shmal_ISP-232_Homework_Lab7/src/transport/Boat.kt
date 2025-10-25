package transport

class Boat (
    name: String = "Баржа",
    speed: Int = 15,
    capacity: Int = 30
) : Transport(name,speed,capacity){
    override fun describe() {
        println("$name, плывет со скоростью: $speed, вместимость: $capacity")
    }

    override fun move() {
        println("$name плывет по воде")
    }

    override fun specialAbility() {
        println("$name может перевозить группу по рекам и озерам")
    }
}