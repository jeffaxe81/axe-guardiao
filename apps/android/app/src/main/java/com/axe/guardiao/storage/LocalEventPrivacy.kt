package com.axe.guardiao.storage
class LocalEventPrivacy(private val dao:EventDao,private val codec:EventCodec){
 suspend fun history(limit:Int,time:Long?=null,id:String?=null):List<com.axe.guardiao.domain.ProtectionEvent> {
 require((time==null)==(id==null))
 val rows=if(time==null)firstPage(limit) else nextPage(time,requireNotNull(id),limit)
 return kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO){rows.map(codec::decode)}
 }
 suspend fun count()=dao.count()
 private suspend fun firstPage(limit:Int):List<EventEntity>{require(validEventPage(limit));return dao.firstPage(limit)}
 private suspend fun nextPage(time:Long,id:String,limit:Int):List<EventEntity>{require(validEventPage(limit));require(time>0 && id.length==36 && java.util.UUID.fromString(id).toString()==id);return dao.after(time,id,limit)}
 suspend fun eraseConfirmed(confirmed:Boolean):Int {require(confirmed);return dao.clearAll()}
}