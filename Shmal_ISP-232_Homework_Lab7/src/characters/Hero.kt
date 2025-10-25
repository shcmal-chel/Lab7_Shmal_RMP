package characters

import magic.Spell
import world.Quest

class Hero(
    name: String,
    var gender: String= "Неизвестный",
    var role: String= "Неизвестный",
    hp: Int = 0,
    var mp: Int = 0,
    var level: Int = 0,
    element: String = "Неизвестный",
    val experience: Int = 0
) : GameCharacter(name,hp,element) {


    fun sayhello(){
        println("Я - $name, мой путь только начинается!")
    }

    fun showStats(){
        println("Имя: $name | Класс: $role | HP: $hp | MP: $mp | Level: $level | Element: $element")
    }

    fun meditate(){
        println("$name медитирует...")
        mp += 20
        println("Мана востановлена! Текущая мана: $mp")
    }

    fun takeDamage(amount: Int){
        println("$name получает $amount урон!")
        hp-= amount
        if (hp<0) {
            die()
            return
        }
    }

    fun castSpell(){
        println("$name применяет магию!")
        if (mp>=10) {
            mp -= 10
            println("Мана уменьшена! Текущая мана: $mp")
        }
        else {
            println("Мана закончилась!")
        }
    }

    fun heal(){
        println("Лечусь! Восстановлено здоровье, потрачено 10 маны.")
        if (mp>=10){
            hp+=10
            mp-=10
        println("Здоровье: $hp | Мана: $mp")
        }
        else {
            println("Недостаточно маны! У вас только $mp")
        }
    }

    fun die(){
        println("Герой умер")
    }

    fun greet(name: String){
        println("Привет, $name!")
    }

    fun attack(enemy: Enemy, damage: Int) {
        println("$name атакует врага ${enemy.name}!")
        enemy.takeDamage(damage)
    }

    fun castSpellOn(enemy: Enemy, spellName: String, damage:Int){
        println("$name использует заклинание '$spellName' против ${enemy.name}!")
        if (element == enemy.element){
            println("Стихии совпадают! Урон снижен.")
            val reducedDamage = damage / 2
            enemy.takeDamage(reducedDamage)
        } else {
            enemy.takeDamage(damage)
        }
    }

    fun duel(opponent: Hero){
        println("Дуэль между $name и ${opponent.name} начинается!")

        println("$name атакует первым!")
        opponent.takeDamage(15)

        println("${opponent.name} отвечает!")
        this.takeDamage(15)

        println("Дуэль завершена.")
        println("Состояние героев:")
        this.showStats()
        opponent.showStats()
    }

    fun isAlive():Boolean{
        return hp>0
    }

    fun canAcceptQuest(quest: Quest) : Boolean{
        val canAccept = when (quest.difficulty.lowercase()){

            "легкий" -> level >= 1
            "средний" -> level >= 3
            "сложный" -> level >= 5
            else -> false
        }

        if (canAccept) {
            println("$name может принять квест '${quest.title}'!")
        } else {
            println("$name не может принять квест '${quest.title}'. Требуется более высокий уровень.")
        }

        return canAccept
    }

    fun canCast(spell: Spell): Boolean {
        val canCast = (spell.name.length <= level * 2) && (spell.height <= 5 && spell.width <= 5)

        if (canCast) {
            println("$name может применить заклинание '${spell.name}'")
        } else {
            println("$name не может применить заклинание '${spell.name}'")
        }
        return canCast
    }

}