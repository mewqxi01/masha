package task01


fun checkAccess(level: Int, hasPass: Boolean) {
    if (level >= 20 && hasPass) {
        println("Доступ разрешён — проходи")
    } else if (level >= 20 && !hasPass) {
        println("Показать командиру")
    } else if (level < 20 && hasPass) {
        println("Пропуск недостаточен — нужен уровень 20")
    } else {
        println("Доступ запрещён")
    }
}

fun inspectCargo(weight: Int, hasWeapon: Boolean, hasForbiddenItems: Boolean) {
    if (hasForbiddenItems) {
        println("Задержать! Обнаружены запрещённые предметы")
    } else if (hasWeapon && weight > 50) {
        println("Пройти досмотр — груз подозрительный")
    } else {
        println("Пропуск разрешён")
    }
}

fun main() {
    println("--- ПРОВЕРКА ДОСТУПА В ЦИТАДЕЛЬ ---\n")

    println("1. Проверка 1: Уровень 25, есть пропуск")
    checkAccess(25, true)

    println("\n2. Проверка 2: Уровень 30, нет пропуска")
    checkAccess(30, false)

    println("\n3. Проверка 3: Уровень 15, есть пропуск")
    checkAccess(15, true)

    println("\n4. Проверка 4: Уровень 10, нет пропуска")
    checkAccess(10, false)

    println("\n" + "-".repeat(50) + "\n")

    println("--- ПРОВЕРКА ГРУЗА ---\n")

    println("1. Сценарий: Есть запрещённые предметы")
    inspectCargo(30, false, true)

    println("\n2. Сценарий: Нет запрещённых, есть оружие, груз тяжёлый (70 кг)")
    inspectCargo(70, true, false)

    println("\n3. Сценарий: Нет запрещённых, нет оружия, груз лёгкий (40 кг)")
    inspectCargo(40, false, false)

    println("\n4. Дополнительный сценарий: Нет запрещённых, есть оружие, груз лёгкий (30 кг)")
    inspectCargo(30, true, false)

    println("\n5. Дополнительный сценарий: Нет запрещённых, нет оружия, груз на границе (50 кг)")
    inspectCargo(50, false, false)
}