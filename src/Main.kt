fun main() {
//    val user1 = User("aysu")
//    val book = Book()
//    val librarian = Library().Librarian()
//    librarian.search("Cinayet ve ceza")
    task73()
}

data class User(
    val id: Int,
    val name: String,
    val email: String
)

fun task73() {
    val users = listOf(
        User(1, "aysu", "aysu@gmail.com"),
        User(2, "aysu2", "aysu2@gmail.com"),
        User(3, "aysu3", "ays3@gmail.com"),
        User(4, "aysu4", "aysu4@gmail.com")
    )

    fun findId(id: Int): User? {
        return users.find { it.id == id }
    }

    val user = findId(1)

    if (user != null){
        val newUser = user.copy(email = "new@gmail.com")
        println("Username: ${newUser.name} email: ${newUser.email}")
    }else{
        println("Istifadeci tapilmadi!")
    }
}


//class User(val name: String, val age: Int) {
//    constructor(name: String) : this(name, 18)
//
//    init {
//        displayInfo()
//    }
//
//    fun displayInfo() {
//        println("Name: $name, age: $age")
//    }
//}

class Library() {
    class Book(val name: String, val price: Int)
    inner class Librarian() {
        fun search(bookName: String) {
            val book1 = Book("Cineyate ve ceza", 10)
            if (book1.name == bookName) {
                println("Kitab tapildi ${book1.price}")
            } else {
                println("Kitab yoxdur!")
            }
        }
    }
}