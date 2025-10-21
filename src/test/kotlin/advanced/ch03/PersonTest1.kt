package advanced.ch03

import org.assertj.core.api.Assertions
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PersonTest1 {

    @Test
    fun isKimTest() {

        val person = Person("김동해물과백")

        assertThat(person.isKim).isTrue()
    }

    @Test
    fun maskingNameTest() {

        val person = Person("홍길동")

        assertThat(person.maskingName).isEqualTo("홍**")
    }
}