package transport

open class Transport(
    val name: String,
    val speed: Int,
    val capacity: Int
){
    open fun describe(){
        println("Название транспорта: $name\nСкорость транспорта: $speed\nВместимость: $capacity")
    }
    open fun move(){
        println("$name движется по тропе.")
    }
    open fun specialAbility(){
        println("$name имеет особенную способность")
    }
}