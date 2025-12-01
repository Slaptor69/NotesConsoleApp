//таблица заметок, с коллекцией всех типов заметок под оберткой Note
class Notebook(private val notebook: MutableList <Note<*>>): CanvasUnit(){
    //рисуем все заметки в нашем блокноте, где разделитель - это две строки
    override fun drawCanvas(): String =
        notebook.mapIndexed { index, note ->
            "[index: $index]\n${note.drawCanvas()}"
        }.joinToString("\n\n")
    //добавление новой заметки
    fun add(note:Note<*>){
    notebook.add(note)
    }
    //удаление заметки из блокнота по индексу
    fun removeAt(index:Int){
        //берем заметку по индексу, если есть
        val note=notebook.getOrNull(index) ?: return
        //очищаем хранилище от этой заметки
        note.willRemove()
        //удаляем из блокнота
        notebook.removeAt(index)
    }
    //метод для того чтобы вернуть note по индексу
    fun getNote(index:Int):Note<*>?=notebook.getOrNull(index)
    //метод для проверки существует ли заметка (полезно там, где мы возвращаем заметку по индексу)
}