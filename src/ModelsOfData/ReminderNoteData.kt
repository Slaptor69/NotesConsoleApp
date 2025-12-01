//модель для заметок напоминаний, т е какие свойства должны иметь
package ModelsOfData

import ID.HasId
import ID.Id
import java.time.LocalDateTime

data class ReminderNoteData(
    val text: String,
    val status: Boolean,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    override val id: Id
) : HasId