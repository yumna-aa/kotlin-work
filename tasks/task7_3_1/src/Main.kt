// Task 7.3.1: list element access

fun main() {
    val numbers = listOf(9, 3, 6, 2, 8, 5)
    println(numbers)
    println(numbers[0])
    println(numbers.slice(2..4))
    println(numbers.first())
    println(numbers.last())
    numbers[0] = 10 // This will cause an error because lists are immutable
    numbers.add(1) // This will also cause an error because lists are immutable
}

// Lists created using the List<> constructor or the listOf() function are immutable by design. This means that you cannot add a new value to such a list, remove any of its values, or replace any of its values.

// However, note that the objects in the list could still change state, if they are of a type that supports such operations.