package artifact

open class MagicItem (
    val name: String,
    val power: Int,
    val rarity: String
){
    open fun describe(){
        println("$name - название артефакта, $power - сила артефакта, $rarity - редкость.")
    }
    open fun use(){
    println("$name с силой $power")
    }
}