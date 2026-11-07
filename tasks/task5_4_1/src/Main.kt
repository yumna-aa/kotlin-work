// Task 5.4.1: main program



fun main(args: Array<String>) {

    val n = args[0]

    when {
        n.isTooLong -> println("$n is over 20 characters long")
        else -> println("$n is under 20 characters long")
    }
}