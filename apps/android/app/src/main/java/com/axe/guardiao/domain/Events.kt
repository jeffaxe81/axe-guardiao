package com.axe.guardiao.domain
import kotlinx.coroutines.ensureActive

enum class EventKind { HELP, WELLBEING, FRAUD_WARNING }
enum class DeliveryState { PENDING, PROVIDER_ACCEPTED, DEVICE_RECEIVED, ACKNOWLEDGED, ATTENDED, EXPIRED }
data class ProtectionEvent(val id: String, val kind: EventKind, val createdAtMillis: Long)
interface EventOutbox {
    suspend fun persist(event: ProtectionEvent)
    // Returns a bounded batch, not a complete history.
    suspend fun pending(): List<ProtectionEvent>
    suspend fun pendingAfter(createdAtMillis:Long,id:String):List<ProtectionEvent>
}
// Local traversal only; callers must not infer remote delivery.
suspend fun EventOutbox.visitPending(maxPages:Int,visit:suspend (ProtectionEvent)->Unit){
 require(maxPages in 1..100)
 var page=pending()
 repeat(maxPages){index->
  if(page.isEmpty())return
  check(page.zipWithNext().all{(a,b)->b.createdAtMillis>a.createdAtMillis || (b.createdAtMillis==a.createdAtMillis && b.id>a.id)})
  for(event in page){kotlinx.coroutines.currentCoroutineContext().ensureActive();visit(event)}
  val last=page.last()
  if(index+1==maxPages)return
  val next=pendingAfter(last.createdAtMillis,last.id)
  check(next.all{it.createdAtMillis>last.createdAtMillis || (it.createdAtMillis==last.createdAtMillis && it.id>last.id)})
  page=next
 }
}
interface FamilyTransport {
    suspend fun dispatch(eventId: String): DeliveryState
}
interface ReputationStore {
    suspend fun lookup(normalizedNumber: String, nowMillis: Long): Assessment
}
interface ModelInference {
    suspend fun classify(text: String): Assessment
}
