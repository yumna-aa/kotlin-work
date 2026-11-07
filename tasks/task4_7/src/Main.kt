// Task 4.7: finding the longest line in a file

import kotlin.io.path.*


import java.io.File

fun main(args: Array<String>) {
    if (args.isEmpty()) {
        println("Please provide a file path as a command line argument.")
        return
    }

    val file = File(args[0])

    if (!file.isFile) {
        println("File not found: ${args[0]}")
        return
    }

    var lineNumber = 0
    var longestLineNumber = 0
    var longestLineLength = 0

    file.forEachLine { line ->
        lineNumber++

        if (line.length > longestLineLength) {
            longestLineLength = line.length
            longestLineNumber = lineNumber
        }
    }

    println("Line number: $longestLineNumber")
    println("Length: $longestLineLength")
}
