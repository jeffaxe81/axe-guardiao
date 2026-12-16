package com.axe.guardiao.domain
import java.util.UUID
class EventProcessor(private val outbox: EventOutbox) {
    suspend fun enqueue(kind: EventKind): ProtectionEvent {
        val event = ProtectionEvent(UUID.randomUUID().toString(), kind, System.currentTimeMillis())
        outbox.persist(event)
        return event
    }
}
