package com.axe.guardiao.domain
fun expiredEventIds(events:List<ProtectionEvent>,now:Long,ttl:Long)=events.filter{isExpired(it,now,ttl)}.map{it.id}.distinct()