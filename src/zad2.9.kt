import java.lang.NumberFormatException

fun main(){
    try
    {
        val num: Int
        println("Введите число:")
        num = readln().toInt()
        val first = num / 100
        val last = num % 10
        if (num > 999 || num < 100)
        {
            println("Введено не трехзначное число")
        }
        else
        {
            when
            {
                first == last -> println("Первое $first и второе $last число равны")
                else -> println("Первое $first и второе $last число не равны")
            }
        }
    }
    catch (e: NumberFormatException)
    {
        println("Введено не число")
    }
}