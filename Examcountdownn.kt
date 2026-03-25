import java.text.SimpleDateFormat
import java.util.Date

fun addExam(subjects: MutableList<String>, dates: MutableList<String>) {
    print("Enter Subject: ")
    val subject = readLine()!!

    print("Enter Date & Time (Example: 25/03/2026 14:30): ")
    val dateTime = readLine()!!

    subjects.add(subject)
    dates.add(dateTime)

    println("Exam added successfully!")
}

fun displayExams(subjects: MutableList<String>, dates: MutableList<String>) {
    if (subjects.isEmpty()) {
        println("No exams found.")
        return
    }

    println("\nExam List:")
    for (i in subjects.indices) {
        val countdown = getCountdown(dates[i])
        println("${i + 1}. ${subjects[i]} -> $countdown")
    }
}

fun getCountdown(dateTime: String): String {
    return try {
        val format = SimpleDateFormat("dd/MM/yyyy HH:mm")
        val examDate = format.parse(dateTime)!!
        val currentDate = Date()

        val diff: Long = examDate.time - currentDate.time

        val days = diff / (1000L * 60 * 60 * 24)
        val hours = (diff / (1000L * 60 * 60)) % 24
        val minutes = (diff / (1000L * 60)) % 60

        // ✅ Reminder Logic Added Here
        if (diff > 0) {
            if (days == 0L && hours < 1) {
                "⚠️ Exam is very soon!"
            } else {
                "$days days $hours hours $minutes minutes left"
            }
        } else {
            "Exam Finished"
        }

    } catch (e: Exception) {
        "Invalid Date Format"
    }
}

fun deleteExam(subjects: MutableList<String>, dates: MutableList<String>) {
    print("Enter subject to delete: ")
    val name = readLine()!!

    var found = false

    for (i in subjects.indices) {
        if (subjects[i].equals(name, ignoreCase = true)) {
            subjects.removeAt(i)
            dates.removeAt(i)
            println("Exam deleted.")
            found = true
            break
        }
    }

    if (!found) {
        println("Exam not found.")
    }
}

fun main() {

    val subjects = mutableListOf<String>()
    val dates = mutableListOf<String>()

    while (true) {
        println("\n--- Exam Countdown App ---")
        println("1. Add Exam")
        println("2. View Exams")
        println("3. Delete Exam")
        println("4. Exit")

        print("Enter choice: ")
        val choice = readLine()!!.toInt()

        when (choice) {
            1 -> addExam(subjects, dates)
            2 -> displayExams(subjects, dates)
            3 -> deleteExam(subjects, dates)
            4 -> {
                println("Exiting program...")
                return
            }
            else -> println("Invalid choice")
        }
    }
}