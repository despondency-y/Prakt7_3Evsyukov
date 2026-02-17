import kotlin.math.*
fun main(){
    try {
        println("Первая сторона:")
        val a = readln().toDouble()
        println("Вторая сторона:")
        val b = readln().toDouble()
        println("Третья сторона:")
        val c = readln().toDouble()
        if (a + b > c && a + c > b && b + c > a && a > 0.0 && b > 0.0 && c > 0.0) {
            val p = (a + b + c) / 2.0
            val s = sqrt(p * (p - a) * (p - b) * (p - c))
            println("Площадь = %.2f".format(s))
        }
        else {println("Ошибка: треугольника с такими сторонами не существует")}
    } catch(e: NumberFormatException) {println("Ошибка: неверный формат данных")}
}