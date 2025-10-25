package world

class Quest(
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String
) : Mission(title,reward) {


    fun printInfo(){
        println("Название квеста: ${this.title}\nВремя выполнения: ${this.duration}\nНаграда: ${this.reward} золотых\nУровень сложности: ${this.difficulty}")
    }

    override fun describe() {
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
    }

    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }

    fun goldPerHour(): Int {
        if (duration==0) return 0
        return reward / duration
    }
}