import ID.HasId
import ID.Id

//класс - хранилище для работы с любыми данными
class Storage<T: HasId> {
    private val db= mutableListOf<T>()
    fun add(item:T){
        db+=item
    }
    fun remove(item:T)=db.remove(item)
    //вернуть все заметки на данный момент
    fun getAll()=db.toList()
    //вернуть элемент хранилища по айдишнику
    fun valueById(id: Id):T?= db.find { it.id == id }
}
