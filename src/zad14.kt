import kotlin.math.*

fun main(){
    try{
        println("a:")
        val a = readln().toDouble()
        println("b:")
        val b = readln().toDouble()
        println("c:")
        val c = readln().toDouble()
        val d = b * b - 4 * a * c
        when {
            d < 0 -> println("Корней нет.")
            else -> {
                val t1 = (-b + sqrt(d)) / (2.0*a)
                val t2 = (-b + sqrt(d)) / (2.0*a)
                if (t1 >=0) {
                    val x1 = sqrt(t1)
                    val x2 = -sqrt(t1)
                    if (x1 == x2) {
                    println("x = $x1")
                    }
                    else println("x1 = $x1, x2 = $x2")
                }
                if (t2 >= 0 && t1 != t2) {
                    val x3 = sqrt(t2)
                    val x4 = -sqrt(t2)
                    if (x3 == x4) println("x = $x3")
                    else println("x3 = $x3, x4 = $x4")
                }
                if (t1 < 0 && t2 < 0) {
                        println("Действительных корней нет")
                }
            }
        }
    }catch(e:NumberFormatException){println("Ошибка: некорректные данные")}
}