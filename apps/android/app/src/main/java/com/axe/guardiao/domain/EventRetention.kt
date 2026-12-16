package com.axe.guardiao.domain
fun expiredEventIds(events:List<ProtectionEvent>,now:Long,ttl:Long)=run{require(now>0 && ttl>0);events.filter{isExpired(it,now,ttl)}.map{it.id}.distinct()}
