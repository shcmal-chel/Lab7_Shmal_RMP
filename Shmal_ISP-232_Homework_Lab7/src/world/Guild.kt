package world

fun main(){

//    val quest = world.Quest("Охота на гоблинов",2,3400,"легкий")
//    val quest = world.Quest()
//    print("Введите название квеста: ")
//    val title = readln()
//    print("Введите время выполнения (в часах): ")
//    val duration = readln().toInt()
//    print("Введите награду (в монетах): ")
//    val reward = readln().toInt()
//    print("Введите уровень сложности: ")
//    val difficulty = readln()
//
//    quest.init("Охота на тролля", 3, 500, "Средний")
//    quest.init("Охота на тролля", 500, 3, "Средний")
//    quest.printInfo()
//
//    val quests = mutableListOf<world.Quest>()
//    for (i in 1..3){
//        println("Добавим квест #$i")
//        val q = world.Quest()
//        print("Название: ")
//        val title = readln()
//        print("Время (ч): ")
//        val duration = readln().toInt()
//        print("Награда: ")
//        val reward = readln().toInt()
//        print("Сложность: ")
//        val difficulty = readln()
//        q.init(title,duration,reward,difficulty)
//        quests.add(q)
//        println()
//    }
//    println("Все доступные квесты: ")
//    for (q in quests){
//        q.printInfo()
//        println()
//    }

//    val quest = world.Quest("Побег из замка", 5,700,"Сложный")
//    println("Квест сложный? ${quest.isHard()}")

//    val quest1 = world.Quest("Hunting",2,300,"Средний")
//    println(quest1.goldPerHour())
//    val quest2 = world.Quest("Fishing",0,500,"Легкий")
//    println(quest2.goldPerHour())

//    val quest = Quest("Поиск артефакта",3,800,"Средний")
//    val contract = Contract("Защита каравана","Гильдия купцов","Охрана груза",1200)
//    val specialOp = SpecialOperation("Операция 'Тень'",2500,2,true)
//
//    println("Информация о квесте:")
//    println("Название: ${quest.title}, Награда: ${quest.reward}")
//
//    println("\nИнформация о контракте:")
//    println("Название: ${contract.title}, Заказчик: ${contract.clientName}")
//
//    println("\nИнформация о спецоперации:")
//    println("Название: ${specialOp.title}")
//    specialOp.showReward()

    val missions = listOf<Mission>(
        Quest("Охота на монстров", 3,600,"Средний"),
        SpecialOperation("Ночной рейд",1500,2,true),
        Contract("Сопровождение каравана", "Гильдия Торговцев","Доставить груз через лес",800,true)
    )

    for (mission in missions){
        mission.describe()
        println("Высокая цена? ${if (mission.isHighReward()) "Да" else "Нет"}")
        println()
    }
}