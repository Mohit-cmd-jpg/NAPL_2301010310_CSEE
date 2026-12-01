data class Student(val name: String, val percentage: Double)

fun main() {
    val students = listOf(
        Student("Asha", 82.5),
        Student("Ravi", 35.0),
        Student("Meena", 67.0),
        Student("John", 48.5)
    )

    val passed = students.filter { it.percentage >= 40 }.map { it.name }
    println("Passed Students: $passed")

    val sorted = students.sortedByDescending { it.percentage }
    println("Sorted Students: ${sorted.map { it.name }}")

    val average = students.map { it.percentage }.average()
    println("Average Percentage: $average")

    val groups = students.groupBy {
        if (it.percentage >= 40) "Pass" else "Fail"
    }

    println("Pass Count: ${groups["Pass"]?.size ?: 0}")
    println("Fail Count: ${groups["Fail"]?.size ?: 0}")
}