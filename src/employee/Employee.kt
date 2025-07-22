package employee

open class Employee(private val name: String, val salary: Double) {
    open fun calculateBonus(): Double {
        return salary * 0.1
    }

    open fun showInfo(){
        println("$name - salary: $salary - bonus: ${calculateBonus()}")
    }
}

class Manager(name: String, salary: Double) : Employee(name, salary) {
    override fun calculateBonus(): Double {
        return salary * 0.15
    }
}

class Developer(name: String, salary: Double) : Employee(name, salary) {
    override fun calculateBonus(): Double {
        return salary * 0.2
    }
}