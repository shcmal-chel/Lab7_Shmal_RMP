package pets

class Bear(name: String) : Pet(name = name, speed = 50, maxHealth = 550) {
    override fun makeSound() {
        println("$name рычит.")
    }
}