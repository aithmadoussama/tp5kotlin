fun factorialIterative(number: Int): Int {
    var accumulator = 1

    for (i in 1..number) {
        accumulator = accumulator * i
    }

    return accumulator
}
fun factorialTrace(number: Int): Int {
    println("Appel de factorialTrace($number)")

    if (number <= 1) {
        println("Base case atteint pour $number, retour 1")
        return 1
    }

    val result = factorialTrace(number - 1) * number
    println("Retour de factorialTrace($number) = $result")
    return result
}
fun factorialRecursive(number: Int): Int {
    if (number <= 1) {
        return 1
    }

    return factorialRecursive(number - 1) * number
}

fun main() {
    println("Lab récursion – Factorielle")

    println("factorialIterative(1) = " + factorialIterative(1))  
    println("factorialIterative(4) = " + factorialIterative(4))  
    println("factorialIterative(5) = " + factorialIterative(5))  
    println("Lab récursion – Factorielle")

    println("=== Version itérative ===")
    println("factorialIterative(4) = " + factorialIterative(4))

    println("=== Version récursive ===")
    println("factorialRecursive(4) = " + factorialRecursive(4))
    println("factorialRecursive(5) = " + factorialRecursive(5))

    println("=== Trace récursive ===")
    val r = factorialTrace(4)
    println("Résultat final = $r")
}