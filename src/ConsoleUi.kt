//класс, который эмулирует юзер интерфейс
class ConsoleUi {
    //перечень всех команд
    fun showMenuList(options:List<String>):Int{
        println("\n------------------------------")
        options.forEachIndexed { index, option -> println("[${index+1}] $option")}
        //возвращаем наш выбор опции
        return readLine()?.trim()?.toIntOrNull()?:0
    }
    //метод который риcует все объекты, которые могут рисоваться
    fun showCanvas(canvasUnit: CanvasUnit){
        println("\n------------------------------")
        println(canvasUnit.drawCanvas())
    }
    //считывание строковых данных
    fun readString(prompt: String, allowCancel: Boolean = false): String? {
        println(prompt)
        if (allowCancel) {
            println("введите строковое значение (пустая строка — отмена)")
        } else {
            println("введите строковое значение")
        }

        val line = readln().trim()
        if (allowCancel && line.isEmpty()) {
            return null
        }
        return line
    }
    //считывание целочисленных данных
    fun readInt(prompt: String, allowCancel: Boolean = false): Int? {
        println(prompt)
        if (allowCancel) {
            println("введите целочисленное значение (пустая строка — отмена)")
        } else {
            println("введите целочисленное значение")
        }

        val line = readln().trim()
        if (allowCancel && line.isEmpty()) {
            return null
        }

        val value = line.toIntOrNull()
        if (value == null) {
            println("некорректное число")
        }
        return value
    }
}