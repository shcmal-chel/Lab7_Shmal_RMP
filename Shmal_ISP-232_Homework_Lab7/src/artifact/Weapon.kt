package artifact

class Weapon (
    name: String,
    power: Int,
    rarity: String,
    val damageType: String,
    val isTwoHanded: Boolean
) : MagicItem(name,power,rarity){
    override fun describe(){
        println("Название артефакта: $name, сила артефакта: $power, редкость: $rarity. Тип урона: $damageType.")
    }
    override fun use(){
       println("Наносит $damageType урон силой $power")
    }
}