package task01

fun main() {
    val formatParticipant: (String, Int) -> String = { name, level ->
        "Участник: $name | Уровень: $level | Звание: ${getRank(level)}"
    }

    val participantInfo = formatParticipant("Эльдар", 15)
    println(participantInfo)
    println()

    val participants = listOf(
        "Арагорн", "Леголас", "Гимли", "Гэндальф", "Фродо", "Боромир"
    )

    println("=== УЧАСТНИКИ ТУРНИРА ===")
    participants.forEach { participant ->
        println("  - $participant")
    }
    println()

    val announceResult: (String) -> Unit = { name ->
        println("РЕЗУЛЬТАТ: $name завершил испытание!")
        println("Время: ${System.currentTimeMillis() % 100000}")
        println("Статус: прошёл квалификацию")
        println()
    }

    announceResult("Арагорн")
    announceResult("Леголас")

    fun prepareForBattle(heroName: String, action: (String) -> Unit) {
        println("ПОДГОТОВКА: $heroName")
        action(heroName)
        println()
    }

    prepareForBattle("Гимли", { name ->
        println("$name точит топор")
        println("$name надевает доспехи")
        println("$name пьёт эль за удачу")
    })

    prepareForBattle("Леголас") { name ->
        println("$name проверяет тетиву лука")
        println("$name маскируется в лесу")
        println("$name высматривает врага")
    }

    val calculateScore: (Int, Int) -> Int = { level, wins ->
        (level * 10) + (wins * 25)
    }

    val score1 = calculateScore(15, 7)
    val score2 = calculateScore(8, 3)
    val score3 = calculateScore(20, 12)

    println("=== ПОДСЧЁТ ОЧКОВ ===")
    println("Участник (уровень 15, побед 7): $score1 очков")
    println("Участник (уровень 8, побед 3): $score2 очков")
    println("Участник (уровень 20, побед 12): $score3 очков")
    println()

    println("=== ДОПОЛНИТЕЛЬНЫЕ УЧАСТНИКИ ===")
    println(formatParticipant("Саруман", 20))
    println(formatParticipant("Галадриэль", 18))
    println(formatParticipant("Элронд", 17))
}

fun getRank(level: Int): String {
    return when {
        level >= 20 -> "Магистр"
        level >= 15 -> "Ветеран"
        level >= 10 -> "Рыцарь"
        level >= 5 -> "Ополченец"
        else -> "Новичок"
    }
}