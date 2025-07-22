package user

class User(private val name: String, private val email: String) {
    private val id = getNewId()

    companion object {
        private var lastId = 0

        fun getNewId(): Int {
            lastId += 1
            return lastId
        }
    }

    fun showDetail(){
        println("Id- $id, name- $name, email- $email")
    }

}