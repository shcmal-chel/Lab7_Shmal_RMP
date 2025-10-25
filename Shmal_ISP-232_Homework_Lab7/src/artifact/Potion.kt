package artifact

class Potion (
    name: String,
    power: Int,
    rarity: String,
    val effectDuration: Int = 0,
    val isConsumable: Boolean
) : MagicItem(name,power,rarity){
    override fun describe(){
        println("Название артефакта: $name, сила артефакта: $power, редкость: $rarity. Длительность эффекта: $effectDuration.")
    }
    override fun use(){
        if(isConsumable){
            println("$name - кончилось.")
        } else {
            println("$name - можно еще выпить.")
        }
    }
}