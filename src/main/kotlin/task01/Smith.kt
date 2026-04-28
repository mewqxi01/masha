package task01

fun craftItem(itemName: String, material: String, durability: Int = 100): String {
    return "$itemName из $material, прочность: $durability"
}

fun enchantDamage(baseDamage: Int, enchantLevel: Int): Int {
    return baseDamage + (enchantLevel * 5)
}

fun orderSummary(customerName: String, itemName: String, material: String, price: Int = 50) {
    println("Заказ от $customerName: $itemName из $material, цена: $price золота")
}

fun main() {
    val sword = craftItem("Меч", "сталь")
    val shield = craftItem("Щит", "мифрил", 250)

    println(sword)
    println(shield)
    println()

    val damage1 = enchantDamage(10, 3)
    val damage2 = enchantDamage(25, 0)

    println("Урон после зачарования: $damage1")
    println("Урон после зачарования: $damage2")
    println()

    orderSummary("Артур", "Меч", "сталь")

    orderSummary(
        material = "алмаз",
        customerName = "Гендальф",
        itemName = "Посох",
        price = 300
    )
    println()

    val hammer = craftItem(
        itemName = "Молот",
        material = "мифрил",
        durability = 300
    )
    println(hammer)

    val damage3 = enchantDamage(20, 2)
    println("Урон после зачарования: $damage3")

    orderSummary(
        material = "серебро",
        customerName = "Ланселот",
        itemName = "Кинжал"
    )
}