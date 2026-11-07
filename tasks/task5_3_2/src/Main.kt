// Task 5.3.2: main program

fun main(args: Array<String>) {
    if (args.size != 1) {
        println("Enter the number of sides in 'Program arguments' field")
        return
    }

    val parts = args[0].split("d")
    
    if (parts.size != 2) {
        println("Error: invalid input")
        return
    }

    val rolls = parts[0].toIntOrNull()
    val sides = parts[1].toIntOrNull()

    if (rolls == null || sides == null) {
        println("Error: invalid input")
        return
    }
    rollDice(sides, rolls)
}