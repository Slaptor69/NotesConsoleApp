//модель для текстовых заметок, т е какие свойства должны иметь
package ModelsOfData

import ID.HasId
import ID.Id
import java.time.LocalDateTime

data class TextNoteData(
    val name: String,
    val text: String,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
    override val id: Id
) : HasId