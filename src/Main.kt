fun main() {
    val list = listOf(1, 2, 3, 4,9,7,3)
//    println(reverseList(list))
    println(maxElement(list))




}

fun <T> reverseList(list: List<T>): List<T> {
    val newList = mutableListOf<T>()
    for (i in list.size - 1 downTo 0) {
        newList.add(list[i])
    }
    return newList
}

fun <T : Comparable<T>> maxElement(list: List<T>): T {
    var max = list[0]
    for (i in list.indices) {
        if (list[i] > max) {
            max = list[i]
        }
    }
    return max
}

data class BankAccount(
    val accountNum: Int,
    val balance: Int,
    val transactionHistory: MutableList<Transaction> = mutableListOf()
)

data class Transaction(
    val type: String,
    val amount: Int
)

class BankProcess{
    val bankMap = mutableMapOf<Int, BankAccount>()

    fun createAccount(accountNum: Int, balance: Int){
        val bankAccount = BankAccount(
            accountNum = accountNum,
            balance = balance
        )
        bankMap[accountNum] = bankAccount
    }

    fun deposit(accountNum: Int, amount: Int){

    }
}