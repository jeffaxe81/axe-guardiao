package com.axe.guardiao.storage
import com.axe.guardiao.domain.*
class RoomEventOutbox(private val dao: EventDao, private val codec: EventCodec): EventOutbox {
    override suspend fun persist(event: ProtectionEvent) = dao.insert(codec.encode(event))
    override suspend fun pending() = dao.pending().map(codec::decode)
}
