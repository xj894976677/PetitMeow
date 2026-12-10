package com.aliothmoon.maafw.constant

import org.junit.Assert.assertEquals
import org.junit.Test

class DefaultDisplayConfigTest {

    @Test
    fun `virtual display is created under the configured name`() {
        assertEquals("joseph cloud game", DefaultDisplayConfig.VD_NAME)
    }
}
