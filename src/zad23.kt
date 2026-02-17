import kotlin.math.*

fun main(){
    try {
        println("Введите X:")
        val x = readln().toDouble()
        println("Введите Y:")
        val y = readln().toDouble()
        when {
            // а
            (y <= x / 3 + 1 && y <= -x + 1 && y >= x - 1 && y >= -x / 3 - 1) ->
                println("Точка попала в область 'а'")
            // б
            ((y in 0.0..2.0 && x >= -1 && x <= 1 && y <= -2 * x + 2 && y <= 2 * x + 2) ||
                    (y >= -2 && y < 0 && x >= -1 && x <= 1)) -> println("Точка попала в область 'б'")
            // в
            ((y in 0.0..2.0 && x >= -1 && x <= 1) ||
                    (y < 0 && x * x + y * y <= 1)) -> println("Точка попала в область 'в'")
            // г
            (y <= x + 1 && y <= -x + 1 && y >= x - 2 && y >= -x - 2) -> println("Точка попала в область 'г'")
            else -> println("Точка не попала ни в одну из областей")
        }
    } catch(e: NumberFormatException){println("Ошибка: некорректные данные")}
}