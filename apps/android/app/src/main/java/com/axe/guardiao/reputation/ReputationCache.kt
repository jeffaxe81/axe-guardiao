package com.axe.guardiao.reputation
import com.axe.guardiao.domain.*
class ReputationCache : ReputationStore {
 private data class State(val entries:Map<String,ReputationEntry>,val clock:SnapshotClock?)
 @Volatile private var snapshot=State(emptyMap(),null)
 @Synchronized fun replace(entries: List<ReputationEntry>, clock:SnapshotClock?=null) { require(entries.size<=10000); require(entries.all{it.expiresAtMillis>0}); require(entries.map { it.e164 }.toSet().size==entries.size); require(entries.all { it.e164.matches(Regex("^[+][1-9][0-9]{6,14}$")) }); snapshot=State(entries.associateBy { it.e164 },clock) }
 @Synchronized fun clear(){snapshot=State(emptyMap(),null)}
 fun local(number:String,now:Long):Assessment = if(now<=0)Assessment(Risk.UNKNOWN) else snapshot.let { state -> state.entries[number]?.takeIf { it.expiresAtMillis>maxOf(now,state.clock?.now()?:now) }?.assessment ?: Assessment(Risk.UNKNOWN) }
 override suspend fun lookup(normalizedNumber:String,nowMillis:Long)=local(normalizedNumber,nowMillis)
}