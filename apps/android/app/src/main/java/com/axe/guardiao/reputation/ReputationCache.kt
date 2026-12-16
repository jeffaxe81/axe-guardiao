package com.axe.guardiao.reputation
import com.axe.guardiao.domain.*
class ReputationCache : ReputationStore {
 @Volatile private var snapshot: Map<String,ReputationEntry> = emptyMap()
 @Synchronized fun replace(entries: List<ReputationEntry>) { require(entries.size<=10000); require(entries.map { it.e164 }.toSet().size==entries.size); require(entries.all { it.e164.matches(Regex("^[+][1-9][0-9]{6,14}$")) }); snapshot=entries.associateBy { it.e164 } }
 fun local(number:String,now:Long):Assessment = snapshot[number]?.takeIf { it.expiresAtMillis>now }?.assessment ?: Assessment(Risk.UNKNOWN)
 override suspend fun lookup(normalizedNumber:String,nowMillis:Long)=local(normalizedNumber,nowMillis)
}