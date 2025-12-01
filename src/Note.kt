import ID.HasId

/*Общий класс для заметки. Передаём через конструктор объект типа ModelsOfData.Data и Storage.
Короче мы в этот класс оборачиваем наш объект типа ModelsOfData.Data,который положили в конструктор, чтобы дать ему свойство
изменения состояния и последующего добавления в хранилище
*/
open class Note<Data: HasId>(data: Data, private val storage: Storage<Data>):CanvasUnit(){
    //сохраняем наш объект в свойство, чтобы закрепить наше текущее состояние объекта ModelsOfData.Data (то что слева это созданное свойство, а справа - то что из конструктора)
    open var data:Data = data
    // благодаря сеттеру мы обновляем и свойство data в Note, и состояние этого объекта в Storage:
    set(value){
        storage.remove(field) //удалем старое состояние data из хранилища
        storage.add(value)//добавляем новое состояние того же data
        field = value//обновляем поле
    }
    //чтобы данные сразу попадали в хранилище, т е все note всех типов автоматичемки будут попадать в Storage своего типа
    init {
        storage.add(data)
    }
    /*метод обновления данных, т е
    До update — у тебя старая data и в Note, и в Storage.
    В момент update(newData): старая data удаляется из Storage, а новая data попадает в Storage;
    Note.data становится новой.
    */
    open fun update(newData:Data){
     data = newData
    }
    //очистка хранилища от одного объекта ModelsOfData.Data (текущей заметки)
    open fun willRemove(){
        storage.remove(data)
    }



}