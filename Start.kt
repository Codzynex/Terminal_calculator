import kotlin.coroutines.EmptyCoroutineContext.plus

fun main() {
    println("pleas chose your language / لطفا زبان خود را انتخاب کنید")
    println("1. English")
    println("2. فارسی")
    var chose = readln()
    var lang = when (chose) {
        "1" -> "en"
        "2" -> "fa"
        else -> {
            println("not found / پیدا نشد")
            return
        }
    }
    if (lang == "en") {
        var contunoe = true
        while (contunoe) {
            println("Enter your first number: ")
            var num1 = readln().toInt()
            println("Enter your operator: + - % *")
            var operator = readln()
            println("Enter your second number: ")
            var num2 = readln().toInt()
            var resual = when (operator) {
                "+" -> num1 + num2
                "-" -> num1 - num2
                "*" -> num1 * num2
                "%" -> num1 / num2
                else -> {
                    num1 == 0 || num2 == 0 && operator == "%"
                    println("Division by zero is not possible")
                }

            }
            println(resual)
            println("--------------------------------")
            println("Do you want to contunoe:  y / n")
            val cont = readln()
            if (cont == "y") {

            }else{
                println("Good luke")
                break
            }
        }
    }
    if (lang == "fa") {
        var contunoes = true
        while (contunoes) {
            println("عدد اول خود را وارد کنید: ")
            var fa_num1 = readln().toInt()
            println("عملیات خود را وارد کنید: + - % *")
            var fa_operator = readln()
            println("عدد دوم خود را وارد کنید: ")
            var fa_num2 = readln().toInt()
            var fa_resual = when (fa_operator) {
                "+" -> fa_num1 + fa_num2
                "-" -> fa_num1 - fa_num2
                "*" -> fa_num1 * fa_num2
                "%" -> fa_num1 / fa_num2
                else -> {
                    fa_num1 == 0 || fa_num2 == 0 && fa_operator == "%"
                    println("Division by zero is not possible")
                }

            }
            println(fa_resual)
            println("--------------------------------")
            println("قصد ادامه دادن دارید؟  بله / خیر")
            val cont = readln()
            if (cont == "بله") {

            }else{
                println("روز خوبی داشته باشید")
                break
            }
        }
    }
}