package ir.adicom.kamkam.utils

import org.junit.Assert.assertEquals
import org.junit.Test

class ScopeFunctionsTest {
    @Test
    fun `invoke apply test`() {
        val user = invokeApply()
        assertEquals("John", user.name)
        assertEquals("44", user.age)
    }

    @Test
    fun `invoke let test`() {
        val count = invokeLet()
        assertEquals(2, count)
    }
}