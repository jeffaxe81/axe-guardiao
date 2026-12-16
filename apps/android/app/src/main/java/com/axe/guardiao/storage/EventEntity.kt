package com.axe.guardiao.storage
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "event_outbox")
data class EventEntity(@PrimaryKey val id: String, val encryptedPayload: ByteArray, val createdAtMillis: Long)
