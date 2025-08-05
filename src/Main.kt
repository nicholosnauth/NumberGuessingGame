//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
val secretNumber = (1..1000).random()
var guess: Int?
var attempts = 0


    println("Please enter your Name to begin")


    val name = readLine()
    println("Hi there $name,guess a number between 1 and 1000!")

    do {
        println("Enter value = ")
        val input = readLine()

        guess = input?.toIntOrNull()

        //Edge cases
        if(guess == null){
            println("Thats not a number ")

            continue

        }

        attempts++

        when{
            guess < secretNumber -> println("Too low")
            guess > secretNumber -> println("Too High")
            else->println("Correct! It took $attempts guesses!")
        }

    }while (guess != secretNumber)

    println("Well Done ")
}