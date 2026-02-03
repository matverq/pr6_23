import java.lang.NumberFormatException

fun main(){
    try
    {
        var num1: Double
        var num2: Double
        var num3: Double
        var num4: Double
        println("Введите сторону a:")
        num1 = readln().toDouble()
        while (num1 <= 0)
        {
            println("Введите сторону a снова(вы ввели неверное значение):")
            num1 = readln().toDouble()
        }
        println("Введите сторону b:")
        num2 = readln().toDouble()
        while (num2 <= 0)
        {
            println("Введите сторону b  снова(вы ввели неверное значение):")
            num2 = readln().toDouble()
        }
        println("Введите сторону c:")
        num3 = readln().toDouble()
        while (num3 <= 0)
        {
            println("Введите сторону c  снова(вы ввели неверное значение):")
            num3 = readln().toDouble()
        }
        println("Введите сторону d:")
        num4 = readln().toDouble()
        while (num4 <= 0)
        {
            println("Введите сторону d  снова(вы ввели неверное значение):")
             num4 = readln().toDouble()
        }
        val min1 = minOf(num1, num2)
        val max1 = maxOf(num1, num2)
        val min2 = minOf(num3, num4)
        val max2 = maxOf(num3, num4)
        when
        {
            min1 < min2 && max1 < max2 -> println("Первый поместится по второй")
            min2 < min1 && max2 < max1 -> println("Второй поместится в первый")
            min1 == min2 && max1 == max2 -> println("Конверты равного размера")
            else -> println("Конверты не помещаются")
        }
    }
    catch (e: NumberFormatException)
    {
        println("Введено не число")
    }
}