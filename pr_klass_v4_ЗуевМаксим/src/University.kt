class University (
    val name: String,
    var students: Int,
    var faculties: Int
) {
    fun average(): Double {
        return students.toDouble() / faculties
    }
    fun isBig(): Boolean {
        return students > 10000
    }
    fun addFaculty() {
        faculties++
        println("Добавлен факультет в $name. Теперь факультетов: $faculties")
    }
}