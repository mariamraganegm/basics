fun main(){
    val  intArray= listOf<Int>(8,0,1,5)
    println("Min value is=${getMin(intArray)}")
}
fun getMin(intArray: List<Int> ): Int{
var min=intArray[0]
    for (num in intArray){
        if (num<min)
            min=num
    }
    return min
}

