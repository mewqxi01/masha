fun main() {
    val chefName: String = "Victoria"
    val cuisineCode: Char = 'I'
    val awardCount: Byte = 3
    val recipeCount: Short = 256
    val restaurantCapacity: Int = 1200
    val totalDishesServed: Long = 5200000L
    val averageRating: Float = 4.85f
    val signatureDishWeight: Double = 0.0325
    val hasMichelinStar: Boolean = true
    val signatureDishes: List<String> = listOf("Карбонара", "Тирамису", "Ризотто")

    println("Профиль шеф-повара: ${chefName}")
    println("Специализация: ${if (cuisineCode == 'I') "итальянская кухня" else "другая кухня"} (код: '${cuisineCode}')")
    println("Награды: ${awardCount}, авторских рецептов: ${recipeCount}")
    println("Ресторан вмещает ${restaurantCapacity} гостей, а за карьеру подано ${totalDishesServed} блюд")
    println("Средний рейтинг: ${averageRating} , вес фирменного блюда: ${signatureDishWeight} кг")
    println("Звезда Мишлен: ${if (hasMichelinStar) "есть " else "нет"}")
    println("Фирменные блюда: ${signatureDishes.joinToString(", ")}")
}