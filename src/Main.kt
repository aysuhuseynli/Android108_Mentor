fun main() {
    val sentence = " Salam aysu   necesen?"
    println(sentence.wordCount())
}

fun String.wordCount(): Int {
    var count = 0
    var inWord = false

    for (char in this) {
        if (char != ' ' && !inWord){
            inWord = true
            count++
        } else if (char == ' '){
            inWord = false
        }
    }
    return count
}

fun Number.isEven(): Boolean{
    return this.toDouble() % 2 == 0.0
}

fun <T: Number> T.isEven(): Boolean{
    return this.toDouble() % 2 == 0.0
}