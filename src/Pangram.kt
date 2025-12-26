fun isPangram(sentence: String): Boolean {
    val letters = sentence
        .lowercase()
        .filter { it in 'a'..'z' }
        .toSet()

    return letters.size == 26
}

fun main() {
    val input = "The quick brown fox jumps over the lazy dog"
    println(isPangram(input))
}
