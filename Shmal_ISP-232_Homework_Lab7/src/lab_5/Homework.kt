package lab_5

import lab_5.GeometryCalculator

fun main(){

    //Задание 1
//    val sword = lab_5.Weapon()
//    sword.showInfo()
//    sword.use()
//    sword.upgrade(10)

    //Задание 2
//    val student1 = lab_5.Student()
//    student1.name = "Иван"
//    student1.age = 18
//    student1.init()
//    student1.introduce()
//    student1.haveBirthday(true)

    //Задание 3
//    val group = lab_5.Group()
//    val student1 = lab_5.Student()
//    val student2 = lab_5.Student()
//
//    student1.name = "Иван"
//    student1.age = 18
//    student2.name = "Егор"
//    student2.age = 27
//
//    group.groupName = "ИСП-232"
//
//    student1.init()
//    student2.init()
//    group.init()
//    group.addStudent("Иван")
//    group.addStudent("Денис")
//    println()
//    group.listStudents()
//    student1.introduce()
//    student2.introduce()
//    println()
//    group.celebrateBirthday()
//    student1.haveBirthday(true)
//    student2.haveBirthday(true)
//    println()
//    group.listStudents()
//    student1.introduce()
//    student2.introduce()

    //Задание 4
    val calculator = GeometryCalculator()

    println("=== ПРЯМОУГОЛЬНИКИ ===")
    calculator.rectangleInfo(4, 5)
    calculator.rectangleInfo(3, 6)

    println("=== ТРЕУГОЛЬНИКИ ===")
    calculator.triangleInfo(3, 4, 5)
    calculator.triangleInfo(5, 5, 5)
    calculator.triangleInfo(2, 3, 4)

    println("=== ОКРУЖНОСТИ ===")
    calculator.circleInfo(5)
    calculator.circleInfo(10)

}