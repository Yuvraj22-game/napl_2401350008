data class Student(
    val name: String,
    val rollNumber: Int,
    val email: String?
)

data class Course(
    val name: String,
    val fees: Double,
    val category: String
)

fun Student.displayDetails() {
    println("Student: $name, Roll number: $rollNumber")
}

fun Course.discountedFees(discountPercent: Double): Double {
    return fees - (fees * discountPercent / 100)
}

class CourseReport {
    var title: String = ""
    private val courseNames = mutableListOf<String>()

    fun addCourse(course: Course) {
        courseNames.add(course.name)
    }

    fun printReport() {
        println(title)
        courseNames.forEach { println(it) }
    }
}

fun courseReport(setup: CourseReport.() -> Unit): CourseReport {
    val report = CourseReport()
    report.setup()
    return report
}

fun main() {
    val student = Student("Asha", 101, null)
    val courses = listOf(
        Course("Kotlin Basics", 5000.0, "Programming"),
        Course("Web Development", 7000.0, "Programming"),
        Course("Database Basics", 4000.0, "Database")
    )

    student.displayDetails()
    println("Email: ${student.email?.uppercase() ?: "Not provided"}")

    val courseNames = courses.map { it.name }
    println("Course names: $courseNames")

    val affordableCourses = courses.filter { it.fees <= 5000.0 }
    println("Courses costing up to 5000: ${affordableCourses.map { it.name }}")

    val totalFees = courses.map { it.fees }.reduce { total, fee -> total + fee }
    println("Total course fees: $totalFees")

    val coursesByCategory = courses.groupBy { it.category }
    println("Courses by category: $coursesByCategory")

    println("Discounted Kotlin Basics fee: ${courses[0].discountedFees(10.0)}")

    val report = courseReport {
        title = "Course Report"
        courses.forEach { addCourse(it) }
    }
    report.printReport()
}
