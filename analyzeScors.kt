fun main() {
    val scores = intArrayOf(8, 5, 1, 3)
    analyzeScores(scores)
}

fun analyzeScores(scores: IntArray) {
    var sum = 0
    for (score in scores) {
        sum += score
    }

    val average = sum.toDouble() / scores.size

    var aboveCount = 0
    var belowCount = 0
    var equalCount = 0

    for (score in scores) {
        if (score > average) {
            aboveCount++
        } else if (score < average) {
            belowCount++
        } else {
            equalCount++
        }
    }

    println("Above average: $aboveCount")
    println("Below average: $belowCount")
    println("Equal average: $equalCount")
}
