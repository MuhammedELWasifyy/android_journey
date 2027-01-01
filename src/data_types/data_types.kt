package data_types

fun main () {
    // String Example
    val firstName : String = "Mohamed"
    val midName : String = "Kamel"
    val lastName : String = "ELWasify"
    println("my first name is: ${firstName} my mid name is: ${midName}, my last name is : ${lastName}")

    val message: String = "Hello World"
    println(message)


    // Int Example
    val number1 : Int = -2147483648
    val number2 : Int = 2147483647
    val result : Int = number1 + number2
    println("Float It ranges from -2147483648 to 2147483647")

    // Byte Example
    val example : Byte = -128
    val example2 : Byte = 127
    println("Byte It ranges from -128 to 127")

    // Short Example
    val firstShort : Short = -32768
    val secondShort : Short = 32767
    println("Short It ranges from -32768 to 32767")

    // Long Example
    val longNumber: Long =  -9223372036854775807L - 1L
    val longNumber2 : Long = 9223372036854775807L
    println("Long It ranges from -9223372036854775807L - 1L to 9223372036854775807L ")

    // Float Example
    val floatNumber: Float = 1.4E-45F
    val floatNumber2 : Float = 3.4028235E38F
    println("Float It ranges from  1.4E-45F to 3.4028235E38F")

    // Booleans Example
    val x: Int = 20
    val y: Int = 30
    val z: Boolean = x >= y
    println(z)

    // Char Example
    val c: Char = 'M'
    println(c)
}