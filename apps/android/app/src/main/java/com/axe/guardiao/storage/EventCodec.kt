package com.axe.guardiao.storage
import com.axe.guardiao.domain.*
import com.axe.guardiao.security.KeystoreCipher
class EventCodec(private val cipher: KeystoreCipher) {
    private fun aad(id: String, time: Long) = "event-v1:$id:$time".encodeToByteArray()
    private fun validate(id:String,time:Long){require(time>0 && id.length==36 && java.util.UUID.fromString(id).toString()==id)}
    fun encode(event: ProtectionEvent):EventEntity {validate(event.id,event.createdAtMillis);val plain=event.kind.name.encodeToByteArray();try{return EventEntity(event.id,cipher.encrypt(plain,aad(event.id,event.createdAtMillis)),event.createdAtMillis)}finally{plain.fill(0)}}
    fun decode(row: EventEntity):ProtectionEvent { validate(row.id,row.createdAtMillis); require(row.encryptedPayload.size in 28..64); val plain=cipher.decrypt(row.encryptedPayload,aad(row.id,row.createdAtMillis)); try{return ProtectionEvent(row.id,EventKind.valueOf(plain.decodeToString(throwOnInvalidSequence=true)),row.createdAtMillis)}finally{plain.fill(0)} }
}
