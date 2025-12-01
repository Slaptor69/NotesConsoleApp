package ID

//здесь мы генерируем наши ID. Синглтон, чтобы у нас был общий счётчик
object IdGenerator {
    private var counter = 0
    fun nextId(): Id = Id((++counter).toString())
}
