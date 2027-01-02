package nl.jacobras.humanreadable

import assertk.assertThat
import assertk.assertions.isEqualTo
import kotlin.test.Test

class HumanReadableNumberEdgeCaseTests {
    init {
        HumanReadable.config.languageTag = "en"
    }

    @Test
    fun floatingPointWithoutWholeNumber() {
        assertThat(HumanReadable.number(0.04, decimals = 2)).isEqualTo("0.04")
        assertThat(HumanReadable.number(00000.00004, decimals = 3)).isEqualTo("0.000")
    }

    @Test
    fun negativeNumber() {
        assertThat(HumanReadable.number(-123456)).isEqualTo("-123,456")
        assertThat(HumanReadable.number(-123)).isEqualTo("-123")
    }

    @Test
    fun negativeNumberWithoutWholeNumber() {
        assertThat(HumanReadable.number(-0.5, decimals = 1)).isEqualTo("-0.5")
        assertThat(HumanReadable.number(-0.25, decimals = 2)).isEqualTo("-0.25")
        assertThat(HumanReadable.number(-0.05, decimals = 2)).isEqualTo("-0.05")
        assertThat(HumanReadable.number(-0.001, decimals = 2)).isEqualTo("0.00")
    }
}