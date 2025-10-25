package lab_5

class GeometryCalculator {

    fun rectangleInfo(width: Int, height: Int){
        val P: Int = 2*(width+height)
        val S: Int = width*height
        println("Прямоугольник $width x $height:\nПериметр: $P\nПлощадь: $S")
        if (S == P){
            println("Удивительно! Периметр равен площади!")
            println()
        }
    }
    fun triangleInfo(side1:Int,side2:Int,side3:Int){
        val P: Int = side1+side2+side3
        println("Треугольник со сторонами: $side1, $side2, $side3")
        if(side1*side1 == (side2*side2)+(side3*side3)) {
            println("Это прямоугольный треугольник!")
        } else {
            println("Это не прямоугольный треугольник")
        }
        println("Периметр: $P")
        println()
    }

    fun circleInfo(radius:Int){
        val S = radius*radius*3.14
        val length = 2*3.14*radius
        println("Окружность с радиусом $radius")
        println("Длина окружности: $length")
        println("Площадь круга: $S")
        println()
    }
}