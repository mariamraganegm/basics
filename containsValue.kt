fun main() {
    val intArray = listOf<Int>(8, 0, 1, 5)
    containsValue(intArray, 3)
}
fun containsValue(intArray: List<Int>, target: Int){
    for (num in intArray) {
        if (num == target) {
            println("Yes")
            return
        }
    }
    println("No")
}