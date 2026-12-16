package com.axe.guardiao.storage
import com.axe.guardiao.domain.*
class RoomEventOutbox(private val dao: EventDao, private val codec: EventCodec): EventOutbox {
    override suspend fun persist(event: ProtectionEvent) = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO){dao.insert(codec.encode(event))}
    override suspend fun pending() = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO){dao.firstPage(MAX_EVENT_PAGE).map(codec::decode)}
    override suspend fun pendingAfter(createdAtMillis:Long,id:String)=kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO){require(createdAtMillis>0 && id.length==36 && java.util.UUID.fromString(id).toString()==id);dao.after(createdAtMillis,id,MAX_EVENT_PAGE).map(codec::decode)}
}
