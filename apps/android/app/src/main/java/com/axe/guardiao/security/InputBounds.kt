package com.axe.guardiao.security
fun boundedText(value:String,max:Int):String? {require(max>0);return value.takeIf{it.length<=max && it.none{c->c=='\u0000'}}}