package com.axe.guardiao.storage
import com.axe.guardiao.domain.*
import com.axe.guardiao.security.KeystoreCipher
class EventCodec(private val cipher: KeystoreCipher) {
    private fun aad(id: String, time: Long) = "event-v1:$id:$time".encodeToByteArray()
    fun encode(event: ProtectionEvent) = EventEntity(event.id, cipher.encrypt(event.kind.name.encodeToByteArray(), aad(event.id,event.createdAtMillis)),event.createdAtMillis)
    fun decode(row: EventEntity):ProtectionEvent { require(row.encryptedPayload.size in 28..64); val plain=cipher.decrypt(row.encryptedPayload,aad(row.id,row.createdAtMillis)); try{return ProtectionEvent(row.id,EventKind.valueOf(plain.decodeToString(throwOnInvalidSequence=true)),row.createdAtMillis)}finally{plain.fill(0)} }
}
