package com.example.v2rayng

import com.example.v2rayng.ui.subscriptionDays
import org.junit.Test
import org.junit.Assert.*

class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun testSubscriptionDaysCalculation() {
        val now = 1_798_705_874_000L
        val expiry = now / 1000 + 1
        assertEquals(1, subscriptionDays(expiry, now))
        assertEquals(31, subscriptionDays(expiry + 30 * 86400, now))
        assertEquals(30, subscriptionDays(expiry - 1 + 30 * 86400, now))
    }

    @Test
    fun testExpiredTodayReturnsZero() {
        val now = 1_798_705_874_000L
        assertEquals(0, subscriptionDays(now / 1000 - 3600, now))
        assertEquals(0, subscriptionDays(now / 1000, now))
        assertNull(subscriptionDays(0, now))
        assertNull(subscriptionDays(null, now))
    }
}
