fun main() {
    val intArray = intArrayOf(1, 0, 3, 6, 2, 5)
    selectionSort(intArray)
    println(intArray.contentToString())
}
fun selectionSort(intArray: IntArray) {
    val n = intArray.size

    for (i in 0 until n - 1) {
        var minIndex = i

        for (j in i + 1 until n) {
            if (intArray[j] < intArray[minIndex]) {
                minIndex = j
            }
        }
        val temp = intArray[i]
        intArray[i] = intArray[minIndex]
        intArray[minIndex] = temp
    }
}