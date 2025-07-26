fun main() {
//    task80()
    task82()
}

fun task80() {
    val orders = mutableListOf<Menu>()
    var isContinue = true

    println("Menu:")
    Menu.entries.forEachIndexed { index, menu ->
        println("${index + 1}.${menu.name}-$${menu.price}")
    }

    while (isContinue) {
        println("Secim edin:")
        val choice = readln().toIntOrNull()

        if (choice != null && choice in 1..Menu.entries.size) {
            val order = Menu.entries[choice - 1]
            orders.add(order)
        } else {
            println("Yemek tapilmadi!")
        }

        println("Davam edek ya yox?(he/yox)")
        val answer = readln()

        isContinue = answer == "he"
    }

    var total = 0.0
    println("Sifarisler:")
    orders.forEach { item ->
        println("${item.name} - $${item.price}")
        total += item.price
    }
    println("Total price - $$total")

}

fun task82() {
    val status = listOf(
        OrderStatus.Shipped,
        OrderStatus.Preparing,
        OrderStatus.Cancelled("beyenmedi"),
        OrderStatus.Delivered("25 iyun")
    )

    status.forEach { item ->
        println(item.status())
    }
}