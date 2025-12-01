//самый обычный форматтер
package date
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class DefaultNoteDateFormatter : NoteDateFormatter {
    private val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")

    override fun format(dateTime: LocalDateTime): String = dateTime.format(formatter)
}
