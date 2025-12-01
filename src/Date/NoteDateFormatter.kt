//общий интерфейс для форматтеров дат
package date
import java.time.LocalDateTime

interface NoteDateFormatter {
    fun format(dateTime: LocalDateTime): String
}