package pets

class Wolf(name: String) : Pet(name = name, speed = 100, maxHealth = 250){
    override fun makeSound() {
        println("$name воет.")
    }
}