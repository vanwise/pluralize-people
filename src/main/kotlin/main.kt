fun main() {
    val likes = 21
    val rest = likes % 100
    val pluralForm = if (rest > 10 && rest < 20 || rest % 10 != 1) "людям" else "человеку"

    println("Понравилось $likes $pluralForm")
}