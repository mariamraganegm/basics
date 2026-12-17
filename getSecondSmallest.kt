fun main(){
    val  intArray= listOf<Int>(1,9,0,5,4,2)
    println("the second smallest number it the array is :${getSecondSmallest(intArray)}")
}
fun getSecondSmallest(intArray: List<Int>): Int {
    var smallestNumber = Int.MAX_VALUE
    var secondSmallestNumber = Int.MAX_VALUE
    for (num in intArray) {
        if (num < smallestNumber) {
            secondSmallestNumber = smallestNumber
            smallestNumber = num
        }else if (num<secondSmallestNumber &&num !=smallestNumber){
            secondSmallestNumber = num
        }
    }
    return secondSmallestNumber
}