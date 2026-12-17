fun main() {
    val scores = intArrayOf(40, 55, 70, 58)
    assignGrades(scores)
}

fun assignGrades(scores: IntArray) {
    var best = scores[0]
    for (score in scores) {
        if (score > best) {
            best = score
        }
    }
    for (i in scores.indices) {
        val score = scores[i]
        val grade = when {
            score >= best - 10 -> "A"
            score >= best - 20 -> "B"
            score >= best - 30 -> "C"
            score >= best - 40 -> "D"

            else -> "F"
        }
        println("Student ${i + 1} score is $score and grade is $grade")
    }
}
