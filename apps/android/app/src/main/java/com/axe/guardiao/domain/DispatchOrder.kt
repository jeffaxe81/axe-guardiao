package com.axe.guardiao.domain
fun dispatchOrder(events: List<ProtectionEvent>) = events.sortedWith(compareBy<ProtectionEvent> { priority(it.kind) }.thenBy { it.createdAtMillis }.thenBy { it.id })
