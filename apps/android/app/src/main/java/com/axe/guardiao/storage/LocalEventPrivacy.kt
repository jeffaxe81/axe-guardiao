package com.axe.guardiao.storage
class LocalEventPrivacy(private val dao:EventDao){
 suspend fun count()=dao.count()
 suspend fun firstPage(limit:Int):List<EventEntity>{require(validEventPage(limit));return dao.firstPage(limit)}
 suspend fun nextPage(time:Long,id:String,limit:Int):List<EventEntity>{require(validEventPage(limit));require(time>0 && id.isNotBlank());return dao.after(time,id,limit)}
 suspend fun eraseConfirmed(confirmed:Boolean):Int {require(confirmed);return dao.clearAll()}
}