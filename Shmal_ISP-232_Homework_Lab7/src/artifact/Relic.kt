package artifact

class Relic (
    name: String,
    power: Int,
    rarity: String,
    val origin: String,
    var charges: Int
) : MagicItem(name,power,rarity){
    override fun describe(){
        println("Название артефакта: $name, сила артефакта: $power, редкость: $rarity. Происхождение - $origin")
    }
    override fun use(){
        if (charges >0) {
            charges--
            println( "Осталось зарядов: $charges")
        } else {
            println("Заряды кончились!!!")
        }
    }
}