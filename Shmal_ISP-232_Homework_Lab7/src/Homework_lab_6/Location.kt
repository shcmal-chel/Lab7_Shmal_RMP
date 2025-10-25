package Homework_lab_6

class Location(
    val name: String,
    val dangerLevel: String,
    val requiredLevel: Int
) {
    fun isDangerous(): Boolean{
        return dangerLevel == "Высокий"
    }

    fun printLocation(){
        println("Название локации: $name\nУровень опасности: $dangerLevel\nНужен уровень: $requiredLevel")
    }

}