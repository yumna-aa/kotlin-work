// Task 5.2.1: main program

fun main(args: Array<String>) {
    if (args.size != 1) {
        println("Enter the radius in 'Program arguments' field")
        return
    }

    val radius = args[0].toDoubleOrNull()
    if (radius == null) {
        println("Error: invalid input")
        return
    }

    println("Area: ${circleArea(radius)}")
    println("Perimeter: ${circlePerimeter(radius)}")
}