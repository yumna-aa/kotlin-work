// Task 5.3.2: rollDice() function

fun rollDice(sides: Int, rolls: Int) {
    if (sides in setOf(4, 6, 8, 10, 12, 20)) {
        println("Rolling a d$sides $rolls times...")
        repeat(rolls) {
            val result = (1..sides).random()
            println("Roll ${it + 1}: $result")
        }
    } else {
        println("Error: invalid number of sides")
    }
}

// println("Roll ${it + 1}: $result") - it represents the current iteration index in the repeat loop, starting forom 0. 
//By adding 1 to it, we get the roll number starting from 1 instead of 0.