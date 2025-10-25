package artifact

fun main(){
    val sword = Weapon(
        name = "Экскалибур",
        power = 95,
        rarity = "Эпическое",
        damageType = "сталь",
        isTwoHanded = true
    )

    val healthPotion = Potion(
        name = "Зелье здоровья",
        power = 50,
        rarity = "Обычное",
        effectDuration = 30,
        isConsumable = true
    )

    val amulet = Relic(
        name = "Амулет Талоса",
        power = 80,
        rarity = "Редкое",
        origin = "нордское",
        charges = 0
    )

    val artifacts: List<MagicItem> = listOf(
        sword,healthPotion,amulet
    )
    for (artifact in artifacts){
        artifact.describe()
        artifact.use()
        println()
    }
}