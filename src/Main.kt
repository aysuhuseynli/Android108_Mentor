fun main() {
//    task55()
//    task56()
    task58()
}

fun task55() {
    val nameList = mutableListOf("aysu", "aygun", "nihat", "nicat", "aysu", "nihat", "nihat")
    val counts = mutableMapOf<String, Int>()

    for (name in nameList) {
        if (counts.containsKey(name)) {
            counts[name] = counts[name]!! + 1
        } else {
            counts[name] = 1
        }
    }

    for ((name, count) in counts) {
        println("$name - $count")
    }
}

fun task56() {
    val numberList = mutableListOf(1, 3, 2, 2, 6, 4, 3, 6, 7, 9, 8)
    val uniqueNumbers = mutableListOf<Int>()

    for (number in numberList) {
        if (!uniqueNumbers.contains(number)) {
            uniqueNumbers.add(number)
        }
    }

    println(uniqueNumbers)

    for (i in 0..<uniqueNumbers.size) {
        for (j in 0..<uniqueNumbers.size - i - 1) {
            if (uniqueNumbers[j] > uniqueNumbers[j + 1]) {
                val temp = uniqueNumbers[j]
                uniqueNumbers[j] = uniqueNumbers[j + 1]
                uniqueNumbers[j + 1] = temp
            }
        }
    }

    println(uniqueNumbers)
}

fun task58() {
    val students = mutableMapOf(
        "alisan" to mapOf("Riyaziyyat" to 80, "Fizika" to 90),
        "aysu" to mapOf("Riyaziyyat" to 90, "Fizika" to 88),
        "aynur" to mapOf("Riyaziyyat" to 70, "Fizika" to 85)
    )

    var highestScore = 0
    var highestScorer = ""
    for ((student, lessons) in students) {
        var totalScore = 0
        for ((lesson, score) in lessons) {
            totalScore += score
        }
        if (totalScore > highestScore) {
            highestScore = totalScore
            highestScorer = student
        }
    }

    println("Highest scorer is $highestScorer - score is $highestScore")

    val highestScoreLesson = mutableMapOf<String, Int>()

    for ((student, lessons) in students){
        for ((lesson, score) in lessons){
            if (!highestScoreLesson.containsKey(lesson) || highestScoreLesson[lesson]!! < score){
                highestScoreLesson[lesson] = score
            }
        }
    }
    println(highestScoreLesson)
}