package variables

fun main() {

    // Read Only Variables with val
    val firstName2: String = "Hazem"
    // firstName2 = "Malek"          ['val' cannot be reassigned.]
    println(firstName2)

    val myAge: Int = 28
    // myAge = 30                    ['val' cannot be reassigned.]
    println(myAge)

    println("==================================")

    // Mutable Variables with --> var
    var firstName = "Mohamed"
    println(firstName)

    var lastName = "ELWASIFY"

    // can reassigned
    lastName = "SCHEBL"
    println(lastName)

    var age = 27
    println(age)

    // check variable is empty or not
    var family = ""
    println(family.isEmpty())


    println("==================================")

    // How to Provide a Type on Kotlin Variables
    var car:String = "BMW"

    // Who does he belong to class
    var car2:String = "BMW"
    println(car2::class)

    // Who does he belong to class
    var number: Int = 25
    println(number::class)
}