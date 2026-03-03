fun main()
{
    val list = arrayOf(
        University("", 0, 0),
        University("", 0, 0),
        University("", 0, 0)
    )
    for (i in 0..2) {
        println("Введите название универа ${i + 1}:")
        val name = readLine() ?: ""

        println("Введите количество студентов:")
        val students = readLine()?.toIntOrNull() ?: 0

        println("Введите количество факультетов:")
        val faculties = readLine()?.toIntOrNull() ?: 0

        list[i] = University(name, students, faculties)
        println()
    }

    println("\nИнформация об универах")
    for (university in list) {
        println("${university.name}: ${university.students} студ, ${university.faculties} фак")
    }

    println("\nКрупные универы (> 10000 студентов):")
    for (university in list) {
        if (university.isBig()) {
            println(university.name)
        }
    }

    println("\nВведите номер универа (1, 2 или 3), в который добавить факультет:")
    val num = readLine()?.toIntOrNull() ?: 1
    val index = num - 1

    if (index in 0..2) {
        list[index].addFaculty()
    } else {
        println("Неверный номер")
    }

    println("\nСреднее студентов на факультет:")
    for (university in list) {
        println("${university.name}: ${university.average()}")
    }

    println("\nОбновленная информация")
    for (university in list) {
        println("${university.name}: ${university.students} студ, ${university.faculties} фак, среднее ${university.average()}")
    }
}

