import ModelsOfData.ReminderNoteData
import ModelsOfData.TextNoteData
import date.DefaultNoteDateFormatter

//отвечает за логику приложения, здесь создаются все объекты и связываются между собой
class NoteApp {
    //метод для звпуска
    fun run(){
        //создаем хранилища для разных типов заметок
        val textStorage= Storage<TextNoteData>()
        val reminderStorage= Storage<ReminderNoteData>()
        //создаем общий список заметок
        val notes= arrayListOf<Note<*>>()
        //создание блокнота
        val notebook= Notebook(notes)
        val consoleUi=ConsoleUi()
        val dateFormatter = DefaultNoteDateFormatter()
        val menu = Menu(
            consoleUi = consoleUi,
            notebook = notebook,
            storageTextNote = textStorage,
            storageReminderNote = reminderStorage,
            dateFormatter = dateFormatter
        )
        //запускаем меню
        menu.run()
    }



}