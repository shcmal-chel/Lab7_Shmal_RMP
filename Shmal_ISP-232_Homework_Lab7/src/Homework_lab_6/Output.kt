package Homework_lab_6

import characters.Enemy
import characters.Hero
import magic.Spell

fun main(){
    //Задание 1
//    val item1 = Item("Sword","Weapon",75)
//    item1.printInfo()

    //Задание 2
//    val location1 = Location("Темный лес","Высокий",15)
//    location1.printLocation()

    //Задание 3
//    val cast1 = Hero("Gena","Male","Mage",150,200,15,"Fire")
//    val spell1 = Spell("Fireball",10,10,"\uD83D\uDD25")
//    cast1.canCast(spell1)
    //Задание 4
    val enemy1 = Enemy("Vrag",100,"Ice")
    println("Уровень агрессии: ${enemy1.calculatePower(3)}")
}