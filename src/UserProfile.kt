class UserProfile(private var password: String) {
    fun login(){
        val loginPass = readln()
        if (loginPass == password){
            println("Successful login!")
        } else{
            println("Password is wrong!")
        }
    }

    fun changePassword(){
        println("Enter old password:")
        val oldPass = readln()
        if (oldPass == password){
            println("Enter new password:")
            val newPass = readln()
            password = newPass
            println("New password is $password")
        } else {
            println("Password is wrong!")
        }
    }
}