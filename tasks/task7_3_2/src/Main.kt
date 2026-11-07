// Task 7.3.1: list element access

fun main() {
    val numbers = mutableListOf(9, 3, 6, 2, 8, 5)
    println(numbers)
    println(numbers[0])
    println(numbers.slice(2..4))
    println(numbers.first())
    println(numbers.last())
    numbers[0] = 10 
    numbers.add(1) 
    println(numbers)
    val numbers2 = mutableListOf(5, 7)
    numbers.addAll(numbers2)
    println(numbers)
    numbers.removeAt(2)
    println(numbers)
    numbers.removeAll(numbers2)
    println(numbers)
    numbers.clear()
    println(numbers)

    val words = listOf("Apple", "Orange", "Apple", "Kiwi")

    println(words.size)
    println(words.isEmpty())
    println(words.lastIndexOf("Apple"))
    println(words.indexOf("Banana"))

    val numbers = listOf(9, 3, 6, 2, 8, 5, 1)
	val chunks = numbers.chunked(3)
	println(chunks)
}

