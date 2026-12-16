package com.axe.guardiao.domain
fun validContactName(name:String)=name.trim().length in 1..80 && name.none{it.isISOControl()}