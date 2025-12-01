import ID.IdGenerator
import ModelsOfData.ReminderNoteData
import ModelsOfData.TextNoteData
import date.NoteDateFormatter
import java.time.LocalDateTime

//Класс, который описывает логику работы с командами терминала
class Menu (val consoleUi: ConsoleUi,
            val notebook: Notebook,
    val storageTextNote:Storage<TextNoteData>,
    val storageReminderNote: Storage<ReminderNoteData>,private val dateFormatter: NoteDateFormatter
){
    //метод, который запускает все
    fun run(){
        while (true){
            consoleUi.showCanvas(notebook)
            val command=consoleUi.showMenuList(listOf("создание заметки","редактирование заметки","удаление заметки","открыть заметку","выход"))
            when(command){
                1-> creatNote()
                2->editNote()
                3->deleteNote()
                4->openNote()
                5->break
                else-> println("неизвестная команда, попробуйте снова!")

            }
        }
    }
    //метод для создания заметки
    fun creatNote(){
        println("введите тип заметки")
        val typeOfNote=consoleUi.showMenuList(listOf("текстовый","напоминание"))
    //рассматриваем разные типы ввода для разных типов заметок
        when (typeOfNote){
            //если пользователь оставил строку пустой, то отменяем действие
           1->{val name=consoleUi.readString("введите имя заметки", allowCancel = true)
               ?: run {
                   println("создание заметки отменено")
                   return
               }
           val text= consoleUi.readString("введите текст заметки", allowCancel = true)
               ?: run {
                   println("создание заметки отменено")
                   return
               }
               val now = LocalDateTime.now()
           val id=IdGenerator.nextId()
            //создаём объект data текстового подтипа, кладем его в хранилище, а потом кладём в notebook
            val data=TextNoteData(name,text,  createdAt = now,
                updatedAt = now, id)
            //создаём конкретный объект TextNote и добавляем в блокнот
            val note= TextNote(data,storageTextNote,dateFormatter)
            notebook.add(note)}


        2->{val text=consoleUi.readString("введите текст заметки", allowCancel = true)
            ?: run {
                println("создание заметки отменено")
                return
            }
            val id=IdGenerator.nextId()
            val now = LocalDateTime.now()
            //аналогично
            val data=ReminderNoteData(text,false,  createdAt = now,
                updatedAt = now,    id)
            storageReminderNote.add(data)
            val note=ReminderNote(data,storageReminderNote,dateFormatter)
            notebook.add(note)}

        else->{println("такого типа заметки нет!")
        }
        }


    }
    //метод для редактирования редкатирования заметки, где нужно ввести индекс заметки, у каждого типа заметок есть свой подметод
    fun editNote(){
        val index=consoleUi.readInt("какую заметку хотите отредактировать (введите индекс)?",allowCancel = true
        ) ?: run {
            println("редактирование отменено")
            return
        }
        //возвращаем нашу заметку через индекс
        val ourNote=notebook.getNote(index)
        if (ourNote == null) {
            println("такой заметки нет!")
            return
        }
        //проверяем тип заметки, которая поступает на вход
        when(ourNote){
            is TextNote->{
                editTextNote(ourNote)
            }
            is ReminderNote->{
                editReminderNote(ourNote)
            }
        }


    }
    //подметод для случая, где нам нужно редактировать текстовый тип заметки
    private fun editTextNote(note:TextNote){
        val editPart= consoleUi.showMenuList(
            listOf(
                "название", "текст"
            )
        )
        when(editPart){
            1->{val newName=consoleUi.readString("введите новое имя", allowCancel = true)
                ?: run {
                    println("изменение отменено")
                    return
                }
                note.rename(newName)
            }
            2->{val newText=consoleUi.readString("введите новый текст", allowCancel = true)
                ?: run {
                    println("создание заметки отменено")
                    return
                }
                note.changeText(newText)
            }
        }

    }
    //подметод для случая, где нам нужно редактировать напоминающий тип заметки
    private fun editReminderNote(note:ReminderNote){
        val editPart= consoleUi.showMenuList(
            listOf(
                "текст", "статус?"
            )
        )
        when(editPart){
            1->{val newText=consoleUi.readString("введите новый текст", allowCancel = true)
                ?: run {
                    println("изменение отменено")
                    return
                }
                note.changeText(newText)
            }
            2->{
                note.changeStatus()
            }
        }

    }
    //метод для удаления заметки, который получает индекс заметки, которую надо удалить
    fun deleteNote(){
        val indexOfDelete=consoleUi.readInt("какую заметку хотите удалить?", allowCancel = true)
            ?: run {
                println("изменение отменено")
                return
            }
        val ourNote=notebook.getNote(indexOfDelete)
        if (ourNote == null) {
            println("такой заметки нет!")
            return
        }
        //у нас в notebook при удалении заметки, она удаляется и из хранилища тоже
        notebook.removeAt(indexOfDelete)
    }
    //метод для того, чтобы открыть заметку, вы вводите индекс
    fun openNote(){
        val indexOfDelete=consoleUi.readInt("какую заметку хотите открыть?", allowCancel = true)
            ?: run {
                println("изменение отменено")
                return
            }
        //возврат заметки по индексу
        val ourNote=notebook.getNote(indexOfDelete)
        if (ourNote == null) {
            println("такой заметки нет!")
            return
        }
        consoleUi.showCanvas(ourNote)
    }

}