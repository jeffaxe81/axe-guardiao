package com.axe.guardiao.storage
class LocalEventPrivacy(private val dao:EventDao){
 suspend fun count()=dao.count()
 suspend fun firstPage(limit:Int):List<EventEntity>{require(validEventPage(limit));return dao.firstPage(limit)}
 suspend fun eraseConfirmed(confirmed:Boolean):Int {require(confirmed);return dao.clearAll()}
}