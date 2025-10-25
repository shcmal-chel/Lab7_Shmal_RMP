package characters

fun main(){
//    val naruto: characters.Hero = characters.Hero()
//    naruto.name = "Наруто Узумаки"
//    naruto.gender = "Мужской"
//    naruto.role = "Хокаге"
//    naruto.hp = 200
//    naruto.mp = 150
//    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role}\nЗдоровье: ${naruto.hp}\nМана: ${naruto.mp}")
//    println()
//    val sasuke = characters.Hero()
//    sasuke.name = "Саске Учиха"
//    sasuke.gender = "Мужской"
//    sasuke.role = "Шиноби-отступник"
//    sasuke.hp = 120
//    sasuke.mp = 180
//    println("Имя: ${sasuke.name} \nПол: ${sasuke.gender} \nКласс: ${sasuke.role}\nЗдоровье: ${sasuke.hp}\nМана: ${sasuke.mp}")
//    println()
//    val hero = characters.Hero()
//    print("Введите имя героя: ")
//    hero.name = readln()
//    print("Введите пол героя: ")
//    hero.gender = readln()
//    print("Введите класс героя: ")
//    hero.role = readln()
//    print("Введите здоровье героя: ")
//    hero.hp = readln().toInt()
//    print("Введите ману героя: ")
//    hero.mp = readln().toInt()
//    print("Введите уровень героя: ")
//    hero.level = readln().toInt()
//    print("Введите стихию героя: ")
//    hero.element = readln()
//
//    println("Имя: ${hero.name} \nПол: ${hero.gender} \nКласс: ${hero.role}\nЗдоровье: ${hero.hp}\nМана: ${hero.mp}\nУровень: ${hero.level}\nСтихия: ${hero.element}")
//    println()
//
//    hero.sayhello()
//    hero.showStats()
//    hero.meditate()
//    hero.takeDamage()
//    hero.castSpell()
//    hero.castSpell()
//    hero.castSpell()
//    hero.castSpell()
//    hero.castSpell()
//    hero.castSpell()
//    hero.castSpell()
//    hero.castSpell()
//    hero.castSpell()
//    hero.castSpell()
//    hero.heal()

//    val hero = characters.Hero()
//    hero.greet( hero.name)
//    hero.greet( "Gavrik")
//
//    hero.takeDamage(30)
//    hero.takeDamage(20)
//    hero.takeDamage(50)

//    val naruto = characters.Hero()
//    naruto.name = "Наруто"
//    naruto.role = "Шиноби"
//    naruto.element = "Ветер"
//
//    val orochimaru = characters.Enemy()
//    orochimaru.name = "Орочимару"
//    naruto.showStats()
//    println("Наруто увидел врага ${orochimaru.name}! Его здоровье - ${orochimaru.hp}")
//    naruto.attack(orochimaru, 25)

//    val naruto = characters.Hero("Наруто","Шиноби","Ветер",150,200,5,"Ветер")
//    naruto.showStats()
//    val kakashi = characters.Hero("Какаши","Шиноби","Молния",250,300,15,"Молния")
//    kakashi.showStats()
//    val orochimaru = characters.Enemy("Орочимару",350,"Ветер")
//    naruto.castSpellOn(orochimaru,"Расенган",30)
//    naruto.duel(kakashi)
//
//    val hero1 = characters.Hero(name = "Артур", hp = 100)
//    println("Герой жив? ${hero1.isAlive()}")
//    val hero2 = characters.Hero(name = "Артур", hp =0)
//    println("Герой жив? ${hero2.isAlive()}")

//    val hero = characters.Hero(name = "Артур", level = 4)
//    val easyQuest = world.Quest("Сбор трав",2,100,"Легкий")
//    val hardQuest = world.Quest("Охотник на дракона",10,1000,"Сложный")
//    hero.canAcceptQuest(easyQuest)
//    hero.canAcceptQuest(hardQuest)

//    val enemy1 = characters.Enemy("Goblin",30)
//    println(enemy1.getThreatLevel())
//    val  enemy2 = characters.Enemy("Orc",100)
//    println(enemy2.getThreatLevel())
//    val enemy3 = characters.Enemy("Dragon",200)
//    println(enemy3.getThreatLevel())
//    val zombie = characters.Enemy("Zombie",-100)
//    println(zombie.getThreatLevel())

//    val blacksmith = NPC("Кузнец Ульфрик",hasQuest = true)
//    println(blacksmith.giveQuest())
//    blacksmith.trade()
//
//    val dragon = Boss("Партурнакс", 500 , "Голос", phaseCount = 4,true)
//    dragon.startPhase(2)
//    println(dragon.dropLoot())
//    dragon.takeDamage(150)

    val enemy: GameCharacter = Enemy("Джин")
    val hero: GameCharacter = Hero("Наруто")
    val npc: GameCharacter = NPC("Торговец")

    (enemy as Enemy).takeDamage(20)
    enemy.takeDamage(20)
    println(enemy.name)
}