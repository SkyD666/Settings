package com.skyd.settings.dsl

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SettingsGroupScopeTest {
    @Test
    fun itemsPreservesCountAndElementCallbacks() {
        val scope = SettingsGroupScopeImpl()
        scope.items(
            count = 3,
            isBaseItem = { it != 1 },
            itemContent = { _ -> },
        )

        val item = scope.items.single() as Item.MultipleItem
        assertEquals(3, item.count)
        assertTrue(item.isBaseItem(0))
        assertTrue(!item.isBaseItem(1))
        assertTrue(item.isBaseItem(2))
    }
}
