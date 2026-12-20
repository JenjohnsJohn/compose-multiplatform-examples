import kotlin.test.*
class ShelfTest {
    @Test fun filter() {
        assertEquals(listOf("Atlas"),matches(listOf("Atlas","Book")," AT "))
        assertTrue(matches(emptyList(),"").isEmpty())
    }
}
