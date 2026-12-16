package com.axe.guardiao.domain
fun isExpired(event: ProtectionEvent, now: Long, ttlMillis: Long): Boolean {
    require(ttlMillis > 0)
    return now >= event.createdAtMillis && now - event.createdAtMillis >= ttlMillis
}
