
// Exercise 1: Nullable Student Profile
fun studentProfile() {
    val studentName: String = "Adnan Abdul Razak Iddrisu"
    val middleName: String? = null

    println("Welcome, $studentName ${middleName ?: "No Middle Name"}")
}

// Exercise 2: Data Class & Extension Function
data class Laptop(val brand: String, val ramGB: Int)

// Extension function
fun Int.toLehmanGigabytes(): String {
    return "$this GB (Lehman Standard)"
}

fun laptopInfo() {
    val laptop1 = Laptop("Dell", 16)
    val laptop2 = Laptop("Apple", 8)

    println("\nLaptop Information:")
    println("${laptop1.brand} RAM: ${laptop1.ramGB.toLehmanGigabytes()}")
    println("${laptop2.brand} RAM: ${laptop2.ramGB.toLehmanGigabytes()}")
}

// Exercise 3: Sealed Class & When Expression
sealed class EnrollmentStatus {
    data class Success(val courseCode: String) : EnrollmentStatus()
    data class Error(val message: String) : EnrollmentStatus()
    object Loading : EnrollmentStatus()
}

fun printStatus(status: EnrollmentStatus) {
    when (status) {
        is EnrollmentStatus.Success -> println("Enrollment Successful: ${status.courseCode}")
        is EnrollmentStatus.Error -> println("Enrollment Error: ${status.message}")
        is EnrollmentStatus.Loading -> println("Loading enrollment...")
    }
}

fun enrollmentTest() {
    val success = EnrollmentStatus.Success("CS101")
    val error = EnrollmentStatus.Error("Enrollment failed")
    val loading = EnrollmentStatus.Loading

    println("\nEnrollment Status:")
    printStatus(success)
    printStatus(error)
    printStatus(loading)
}

// Main function (runs everything)
fun main() {
    studentProfile()
    laptopInfo()
    enrollmentTest()
}