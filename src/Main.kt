fun main(){
//    task44()
//    task45()
//    task46()
//    task47()
//    task48()
//    task49()
//    task50()
    task51()
}

fun task44(){
    for (i in 1..100){
        if(i%3==0 && i%5==0){
            continue
        }
        print("$i ")
    }
}

fun task45(){
    while (true){
        val password = readln()

        if (password.length<8) {
            println("Wrong password!")
            break
        }
        println(password)
    }
}

fun task46(){
    val matrix = arrayOf(
        arrayOf(1,2,3),
        arrayOf(4,5,6),
        arrayOf(7,5,8)
    )

    val number = readln().toInt()

    outer@for (i in matrix.indices){
        for (j in matrix[i].indices){
            if (number==matrix[i][j]){
                println("$number ${i+1} arrayin ${j+1} indexinde.")
                break@outer
            }
        }
    }
}

fun task47(){
    while (true){
        val number = readln().toInt()
        if (number==0){
            println("Dovr dayandi!")
            break
        } else if (number<0){
            println("Menfi eded!")
            continue
        }
        println("Number: $number")
    }
}

fun task48(){
    val matrix = arrayOf(
        arrayOf(1,2,3),
        arrayOf(4,5,6),
        arrayOf(7,5,8)
    )

    for (i in matrix.indices){
        println(matrix[i][i])
    }
}

fun task49(){
    val list = arrayOf(1, 2, 3, 2, 4, 5, 4, 7)
    val newList = mutableListOf<Int>()

    for (i in list){
        if (!newList.contains(i)){
            newList.add(i)
        }
    }
    println(newList)
}

fun task50(){
    var count = 0
    var sum = 0
    for (i in 1..5){
        val number = readln().toInt()
        if (number<0){
            continue
        } else{
            count+=1
        }
        sum+=number
    }
    val average = sum/count
    println(average)
}

fun task51(){
    for (i in 1.. 10){
        for (j in 1..10){
            if (i == 5 || j == 5){
                continue
            }
            println("$i*$j = ${i*j}")
        }
        println()
    }
}