package com.axe.guardiao.storage
import com.axe.guardiao.domain.*
import com.axe.guardiao.security.KeystoreCipher
class EventCodec(private val cipher: KeystoreCipher) {
    private fun aad(id: String, time: Long) = "event-v1:$id:$time".encodeToByteArray()
    fun encode(event: ProtectionEvent) = EventEntity(event.id, cipher.encrypt(event.kind.name.encodeToByteArray(), aad(event.id,event.createdAtMillis)),event.createdAtMillis)
    fun decode(row: EventEntity) = ProtectionEvent(row.id, EventKind.valueOf(cipher.decrypt(row.encryptedPayload,aad(row.id,row.createdAtMillis)).decodeToString()),row.createdAtMillis)
}
