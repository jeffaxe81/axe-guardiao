package com.axe.guardiao.reputation
import com.axe.guardiao.domain.*
class LocalReputation(private val entries: Map<String, ReputationEntry>): ReputationStore {
    override suspend fun lookup(normalizedNumber: String, nowMillis: Long): Assessment =
        entries[normalizedNumber]?.takeIf { it.expiresAtMillis > nowMillis }?.assessment ?: Assessment(Risk.UNKNOWN)
}
