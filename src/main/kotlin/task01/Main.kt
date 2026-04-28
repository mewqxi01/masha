package task01

fun printWelcome() {
    println("Добро пожаловать в систему героев!")
}

fun printHeroName(name: String) {
    println("Имя героя : $name")
}

fun describeHero(name: String, heroClass: String, level: Int) {
    println("Класс: $heroClass")
    println("Уровень: $level")
    println("Описание: Герой $name класса $heroClass на уровне $level")

}

fun showHeroStats(name: String, heroClass: String = "Воин", level: Int = 1) {
    println("[$name | $heroClass | Уровень : $level]")
}

fun calculatePower(strength: Int, agility: Int): Int {
    return strength * 3 + agility * 2
}

fun quickPower(strength: Int, agility: Int) = strength * 3 + agility * 2


val greetHero: (String) -> String = { name -> "Привет, $name! Готов к приключениям?"}

val attackLog: (String, Int) -> Unit = { name, damage ->
    println("$name наносит $damage единиц урона!")
}

val calculatrDamage: (Int, Int) -> Int = { power, multiplier -> power * multiplier}

fun executeEvent(heroName: String, event: (String) -> Unit) {
    println("---Событие для $heroName---")
    event(heroName)
}

fun checkLevel(level: Int) {
    if (level >= 10) {
        println("Герой опытный - уровень $level")
    }
}

fun checkHealth(hp: Int) {
    if (hp > 0) {
        println("Герой жив - HP: $hp")
    } else {
        println("Герой поражен!")
    }
}

fun heroRank(level: Int) {
    if (level >= 20) {
        println("Ранг: легенда")
    } else if (level >= 10) {
        println("Ранг: ветеран")
    } else if (level >= 5) {
        println("Ранг: боец")
    } else {
        println("Ранг: новичок")
    }
}

fun canUseSkill(hp: Int, mana: Int) {
    if (hp > 0 && mana >= 20) {
        println("Умение доступно - HP: $hp, мана: $mana")
    } else {
        println("умение недоступно - HP: $hp, мана: $mana")
    }
}

fun main() {
    println("КАРТОЧКА ГЕРОЯ")
    printWelcome()
    printHeroName("Артемида")
    describeHero("Артемида", "Лучница", 15)
    describeHero(level = 20, heroClass = "Воин", name = "Топ")
    showHeroStats("Новичок")
    showHeroStats("Артемида", "Лучница", 15)
    val power = calculatePower(10, 15)
    println("Сила удара: $power")
    println(greetHero("Артемида"))
    val skills = listOf("Меткий выстрел", "Уклонение", "Охота в темноте")
    println("Навыки героя:")
    skills.forEach { println("- $it") }
    attackLog("Артемида", 85)
    val result = calculatrDamage(85, 2)
    executeEvent("Артемида", { name -> println("$name использует Меткий выстрл!") })
    executeEvent("Топ", { name -> println("$name использует удар молнии!") })
    executeEvent("Артемида") {name ->
        println("$name принимает защитную стойку!")
    }
    println("Кричитический удар! Итоговый урон: $result")
    checkLevel(15)
    checkLevel(5)
    checkHealth(75)
    checkHealth(0)
    heroRank(25)
    heroRank(12)
    heroRank(6)
    heroRank(2)
    canUseSkill(80, 30)
    canUseSkill(80, 5)
    canUseSkill(0, 50)
    println("КОНЕЦ КАРТОЧКИ")
}
