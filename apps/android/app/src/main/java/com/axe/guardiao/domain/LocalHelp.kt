package com.axe.guardiao.domain
class LocalHelp(private val processor:EventProcessor){
 suspend fun recordHelp()=processor.enqueue(EventKind.HELP)
 suspend fun recordWellbeing()=processor.enqueue(EventKind.WELLBEING)
}