package com.aliothmoon.maafw.constant

import org.junit.Assert.assertEquals
import org.junit.Test

class DefaultDisplayConfigTest {

    @Test
    fun `virtual display is created under the configured name`() {
        assertEquals("joseph 云游戏", DefaultDisplayConfig.VD_NAME)
    }
}
