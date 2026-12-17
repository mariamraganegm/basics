fun main() {
    val intArray = intArrayOf(1, 4, 2, 5, -1, 8)
    println(calculateEven(intArray))
}

fun calculateEven(intArray: IntArray): Int {
    var sum = 0
    for (num in intArray) {
        if (num % 2 == 0) {
            sum += num
        }
    }
    return sum
}
