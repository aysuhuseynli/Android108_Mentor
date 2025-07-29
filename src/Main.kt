fun main() {
//    val sumNumber: (Int, Int) -> Int = { num1, num2 -> num1 + num2 }
//    task85(num1 = 20, num2 = 30, sumNumber = sumNumber)

//    val check: (Int) -> String = {
//        when{
//            it > 0 -> "Musbetdir!"
//            it < 0 -> "Menfidir!"
//            else -> "0-dir!"
//        }
//    }
//    task86(5) { check(it) }

//    val square: (Int) -> Int = { it * it }
//    val list = listOf(2,5,6,20,48)
//    task87(list = list, square = square)
//    task(list = list) {squareFun(it)}

    task90()
}

fun task85(num1: Int, num2: Int, sumNumber: (Int, Int) -> Int) {
    println(sumNumber(num1, num2))
}

fun task86(num: Int, check: (Int) -> String) {
    println(check(num))
}

fun check(num: Int): String {
    return when {
        num > 0 -> "Musbetdir!"
        num < 0 -> "Menfidir!"
        else -> "0-dir!"
    }
}

fun task87(list: List<Int>, square: (Int) -> Int){
    list.forEach {
        print("${square(it)} ")
    }
}

fun task(list: List<Int>, square: (List<Int>) -> List<Int>){
    println(square(list))
}

fun squareFun(list: List<Int>): List<Int>{
    val squareList = mutableListOf<Int>()
    list.forEach { squareList.add(it*it) }
    return squareList
}

fun task90(){
    val maxNumber = fun(num1: Int, num2: Int) : Int {
        return if (num1 > num2) num1 else num2
    }
    println(maxNumber(5,8))
}

fun maxNumber(num1: Int, num2: Int) : Int {
    return if (num1 > num2) num1 else num2
}