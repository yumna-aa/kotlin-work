// Task 5.1.2: main program

fun main(args: Array<String>) {
    
    if (args.isEmpty()) {

    rollDie()
    return

    }
    
    if (args.size != 1) {
        println("Enter the number of sides in 'Program arguments' field")
        return
    }

    val sides = args[0].toIntOrNull()
    if (sides == null) {
        println("Error: invalid input")
        return
    }

    rollDie(sides)
}
    
