package mate.academy

fun getMinAndMax(inputArray: IntArray): IntArray {
    var highestNumber = inputArray[0]
    var lowestNumber = inputArray[0]

    for (index in 1 until inputArray.size) {
        var currentNumber = inputArray[index]
        if (highestNumber < currentNumber) {
            highestNumber = currentNumber
        } else if (lowestNumber > currentNumber) {
            lowestNumber = currentNumber
        }
    }
    return intArrayOf(lowestNumber, highestNumber)
}
