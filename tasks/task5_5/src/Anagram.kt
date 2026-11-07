// Task 5.1.1: anagrams() function


infix fun String.anagramOf (other: String) = this.length == other.length && this.lowercase().toList().sorted() == other.lowercase().toList().sorted()

// infix notation only has a single parameter, so we can use it to compare two strings for anagram status 