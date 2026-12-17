fun main() {
    val intArray = intArrayOf(1, 2, 3, 1, 3, 6)
    countGeneral(intArray)
}

fun countGeneral(intArray: IntArray) {
    val counts = LinkedHashMap<Int, Int>()//بتخزن الرقم انه Int(key)ويتخزن عدد تكراره فشكل int (value) وlinked عشان تحافظ علي ترتيبهم

    for (num in intArray) {
        val currentCount = counts[num] ?: 0
        counts[num] = currentCount + 1
    }

    for ((num, count) in counts) {
        println("$num->$count")
    }
}
