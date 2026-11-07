// Task 7.7.1: statistics functions

fun median(numbers: List<Float>) : Float {

    val sorted = numbers.sorted()
    
    return if (sorted.size % 2 == 0) {
        (sorted[sorted.size / 2] + sorted[sorted.size / 2 - 1]) / 2
    } else {
        sorted[sorted.size / 2]
    }
}