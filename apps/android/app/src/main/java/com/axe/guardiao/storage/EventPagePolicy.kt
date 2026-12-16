package com.axe.guardiao.storage
const val MAX_EVENT_PAGE=100
fun validEventPage(limit:Int)=limit in 1..MAX_EVENT_PAGE
