package lab_5

class Group {
    var groupName = "Неизвестная Группа"
    var studentName = "Список Пуст"

    fun init (){
        println("Создан объект группа ")
    }

    fun addStudent(student: String){
        println("Студент $student добавлен в группу $groupName")
    }

    fun listStudents(){
        println("Студенты группы $groupName: ")
    }

    fun celebrateBirthday(){
        println("В группе $groupName празднуют дни рождения!")
    }
}