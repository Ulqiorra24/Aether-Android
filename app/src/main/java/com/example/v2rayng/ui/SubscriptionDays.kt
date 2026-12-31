package com.example.v2rayng.ui

internal fun subscriptionDays(expirySeconds: Long?, nowMs: Long): Int? {
    if (expirySeconds == null || expirySeconds <= 0) return null
    val diff = expirySeconds * 1000L - nowMs
    return if (diff <= 0) 0 else ((diff - 1) / 86_400_000L + 1).toInt()
}
