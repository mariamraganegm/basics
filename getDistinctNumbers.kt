fun main() {
    val intArray = intArrayOf(1, 2, 3, 2, 1, 6, 3, 4, 5, 2)
    getDistinctNumbers(intArray)
}

fun getDistinctNumbers(intArray: IntArray) {
    val distinctNumbers = mutableListOf<Int>()

    for (num in intArray) {
        if (num !in distinctNumbers) {
            distinctNumbers.add(num)
        }
    }

    println("The number of distinct numbers is ${distinctNumbers.size}")
    println("The distinct numbers are: ${distinctNumbers.joinToString(" ")}")
}
