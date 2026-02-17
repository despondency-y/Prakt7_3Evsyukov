import kotlin.math.*
fun main(){
    try{
        println("Радиус окружности: ")
        val r = readln().toDouble()
        if (r > 0.0){
            val D = 2 * PI * r
            val S = PI * r * r
            println("Длина окружности = %.2f".format(D))
            println("Площадь круга = %.2f".format(S))
        }
        else {
            println("Радиус должен быть больше нуля.")
        }
    } catch(e: NumberFormatException) {println("Ошибка: некорректные данные")}
}