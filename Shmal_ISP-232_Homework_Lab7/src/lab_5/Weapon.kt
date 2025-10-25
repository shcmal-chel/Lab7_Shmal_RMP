package lab_5

class Weapon {
    var name: String = "Оружие"
    var damage: Int = 10
    var durability: Int = 100
    var type: String = "Обычное"

    fun showInfo(){
        println("| Название: $name |\n| Прочность: $durability   |\n| Урон: $damage         |\n| Тип: $type     |")
    }

    fun use() {
        println("$name теряет прочность!")
        if (durability >= 10) {
            durability -= 10
            println("Прочность оружия снижена на: $durability")
        } else {
            println("Оружие сломано!")
        }
    }

    fun upgrade(bonus:Int){
        println("Ваше оружие получило бонус к атаке!")
        damage+=bonus
        println("Урон оружия учитывая бонус к атаке: $damage")
    }
}