
fun main(){
    try{
        println("Введите трёхзначное число:")
        val K = readln().toInt()
        if (K in 100..999) {
            val x1 = K / 100
            val x2 = (K / 10) % 10
            val x3 = K % 10
            val diff1 = x2 - x1
            val diff2 = x3 - x2
            when {
                diff1 == diff2 -> println("Цифры $x1 $x2 $x3 образуют арифметическую последовательность.")
                else -> println("Цифры не образуют арифметическую последовательность.")
            }
        }
        else {println("K - не является трёхзначныйм числом.")}
    }catch(e:NumberFormatException){println("Ошибка: некорректные данные")}
}