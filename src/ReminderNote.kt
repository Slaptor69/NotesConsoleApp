//тип заметки напоминания
import ModelsOfData.ReminderNoteData
import date.NoteDateFormatter
import java.time.LocalDateTime

class ReminderNote(data: ReminderNoteData, storage: Storage<ReminderNoteData>,private val dateFormatter: NoteDateFormatter):Note<ReminderNoteData>(data, storage){
    val done:String
        //геттер для того, чтобы у нас при update текст всегда соответсвовал текущему состоянию статуса
        get()= if (data.status) "статус: выполнено" else "статус: не выполнено"
    override fun drawCanvas(): String ="""
        [id:${data.id.value}] ${data.text} $done
        создано:   ${dateFormatter.format(data.createdAt)}
        изменено:  ${dateFormatter.format(data.updatedAt)}
    """.trimIndent()
    //метод для изменения имени заметки (понадобится при изменении заметки в меню)
    fun changeText(string: String){
        update(data.copy(text = string,updatedAt = LocalDateTime.now()),)
    }
    //метод для изменения статуса заметки (понадобится при изменении заметки в меню)
    fun changeStatus(){
        update(data.copy( status = !data.status,updatedAt = LocalDateTime.now()))
    }
}