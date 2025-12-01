//текстовый тип заметки, наследуемся от главного класса, используем ие же data и storage, но с только важно использовать модель для текстовой заметки
import ModelsOfData.TextNoteData
import date.NoteDateFormatter
import java.time.LocalDateTime

class TextNote(data: TextNoteData, storage: Storage<TextNoteData>,private val dateFormatter: NoteDateFormatter): Note<TextNoteData>(data, storage){

    //метод который выводит сначала айдишник, потом имя потом и снизу текст заметки
    override fun drawCanvas(): String = """
        [id:${data.id.value}] ${data.name}
        ${data.text}
        создано:   ${dateFormatter.format(data.createdAt)}
        изменено:  ${dateFormatter.format(data.updatedAt)}
    """.trimIndent()
    //метод для изменения имени заметки (понадобится при изменении заметки в меню)
    fun rename(string: String){
        update(data.copy(name = string, updatedAt = LocalDateTime.now()))
    }
    //метод для изменения текста заметки (понадобится при изменении заметки в меню)
    fun changeText(string: String){
        update(data.copy(text = string,updatedAt = LocalDateTime.now()))
    }

}