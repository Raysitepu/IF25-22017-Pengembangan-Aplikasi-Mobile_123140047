import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class TodoListTest {
    private lateinit var todoList: TodoList

    @BeforeEach
    fun setUp() { todoList = TodoList() }

    @Test
    fun testNewListIsEmpty() { assertTrue(todoList.isEmpty()) }

    @Test
    fun testAddIncreasesSize() {
        todoList.add("Belajar Kotlin")
        assertEquals(1, todoList.size())
    }

    @Test
    fun testRemoveExistingItem() {
        todoList.add("Belajar Kotlin")
        val removed = todoList.remove("Belajar Kotlin")
        assertTrue(removed)
        assertEquals(0, todoList.size())
    }
}
