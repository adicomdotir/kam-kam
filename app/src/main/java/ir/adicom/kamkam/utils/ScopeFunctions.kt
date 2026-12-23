package ir.adicom.kamkam.utils

data class User(
    var name: String,
    var age: Int
)

fun invokeApply(): User {
    val user = User("Ali", 30).apply {
        this.age = 44
        this.name = "John"
    }
    return user
}

fun invokeLet(): Int {
    val users = listOf(User("John", 20), User("Jenny", 56), User("Joe", 65))
    val cell = users.map { it.age }.filter { it > 50 }.size
        .let {
            print("Amount of users above 50 $it")
            it
        }
    return cell
}