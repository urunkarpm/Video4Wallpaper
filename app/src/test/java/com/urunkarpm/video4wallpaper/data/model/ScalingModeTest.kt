package com.urunkarpm.video4wallpaper.data.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ScalingModeTest {

    @Test
    fun `fromName resolves known modes case-insensitively`() {
        assertEquals(ScalingMode.CROP, ScalingMode.fromName("crop"))
        assertEquals(ScalingMode.FIT, ScalingMode.fromName("FIT"))
        assertEquals(ScalingMode.STRETCH, ScalingMode.fromName("Stretch"))
    }

    @Test
    fun `fromName defaults to CROP for null or unknown values`() {
        assertEquals(ScalingMode.CROP, ScalingMode.fromName(null))
        assertEquals(ScalingMode.CROP, ScalingMode.fromName(""))
        assertEquals(ScalingMode.CROP, ScalingMode.fromName("UNKNOWN_MODE"))
    }
}
