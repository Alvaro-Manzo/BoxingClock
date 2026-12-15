package com.antoinelabpixel.boxingclock

import com.antoinelabpixel.boxingclock.model.TimerSettings
import org.junit.Assert.assertEquals
import org.junit.Test

class TimerSettingsBellTest {
    @Test
    fun defaultBellCounts_twoAtRoundStart_threeAtRoundEnd() {
        val defaults = TimerSettings()
        assertEquals(2, defaults.startBellCount)
        assertEquals(3, defaults.endBellCount)
    }
}
