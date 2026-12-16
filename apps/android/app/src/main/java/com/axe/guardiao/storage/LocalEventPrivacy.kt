package com.axe.guardiao.storage
class LocalEventPrivacy(private val dao:EventDao){
 suspend fun count()=dao.count()
 suspend fun eraseConfirmed(confirmed:Boolean):Int {require(confirmed);return dao.clearAll()}
}