package lab_5

class Student {
    var name: String = "Неизвестно"
    var age: Int = 18

    fun init (){
        println("Создан объект студент ")
    }

    fun introduce(){
        println("Меня зовут $name, мне $age лет")
    }

    fun haveBirthday(bd: Boolean){
        if (bd == true){
            age+=1
            println("$name празднует день рождения! Теперь ему $age лет")
        } else {
            println()
        }
    }
}