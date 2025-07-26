sealed class OrderStatus {
    abstract fun status(): String

    data object Preparing: OrderStatus(){
        override fun status() = "Hazirlanir..."
    }

    data object Shipped: OrderStatus(){
        override fun status() = "Gonderilir..."
    }

    class Delivered(private val deliveryDate: String): OrderStatus(){
        override fun status() = "Catdirildi - $deliveryDate..."
    }

    class Cancelled(private val message: String): OrderStatus(){
        override fun status() = "Legv olundu - $message..."
    }
}