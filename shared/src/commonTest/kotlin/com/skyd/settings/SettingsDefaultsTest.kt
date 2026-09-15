package com.skyd.settings

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SettingsDefaultsTest {
    @Test
    fun styleDefaultsProvideConsistentSpacingAndEnabledState() {
        val style = SettingsStyle()

        assertEquals(16f, style.itemTopBottomSpace.value)
        assertEquals(16f, style.itemHorizontalSpace.value)
        assertEquals(1f, style.itemVerticalSpace.value)
        assertEquals(14f, style.baseItemVerticalPadding.value)
        assertTrue(style.baseItemEnabled)
    }
}
