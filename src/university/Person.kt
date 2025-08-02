package university

open class Person(protected val name: String, val age: Int) {
    open fun getInfo() = "Adi: $name - Yasi: $age"
}

class Student(name: String, age: Int, private val faculty: String) : Person(name, age) {
    override fun getInfo(): String {
        return "Adi: $name - Yasi: $age - Fakulte: $faculty"
    }
}

class Teacher(name: String, age: Int, private val subject: String) : Person(name, age) {
    override fun getInfo(): String {
        return "Adi: $name - Yasi: $age - Fenn: $subject"
    }
}