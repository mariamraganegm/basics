fun main() {
    val intArray = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    reverseArray(intArray)
}

fun reverseArray(intArray: IntArray) {
    for (i in intArray.size - 1 downTo 0) {
        print("${intArray[i]} ")
    }
}
