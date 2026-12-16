package com.axe.guardiao.domain
fun isExpired(event: ProtectionEvent, now: Long, ttlMillis: Long): Boolean {
    require(ttlMillis > 0)
    if(event.createdAtMillis<=0 || now<=0)return false
    return now >= event.createdAtMillis && now - event.createdAtMillis >= ttlMillis
}
