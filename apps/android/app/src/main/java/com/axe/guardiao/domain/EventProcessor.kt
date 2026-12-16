package com.axe.guardiao.domain
import java.util.UUID
class EventProcessor(private val outbox: EventOutbox) {
    suspend fun enqueue(kind: EventKind): ProtectionEvent {
        val now=System.currentTimeMillis()
        check(now>0) { "Invalid event clock" }
        val event = ProtectionEvent(UUID.randomUUID().toString(), kind, now)
        outbox.persist(event)
        return event
    }
}
