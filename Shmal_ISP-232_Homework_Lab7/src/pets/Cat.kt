package pets

class Cat(name: String) : Pet(name = name, speed = 80, maxHealth = 150){
    override fun makeSound() {
        println("$name мяукает.")
    }
}