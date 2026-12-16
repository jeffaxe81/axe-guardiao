package com.axe.guardiao.message
data class PixField(val tag: String,val value: String)
fun parsePixFields(raw: ByteArray): List<PixField>? {
 if(raw.size !in 4..4096) return null
 var i=0; val fields=mutableListOf<PixField>(); val seen=mutableSetOf<String>()
 while(i<raw.size){
 if(raw.size-i<4) return null
 if((i until i+4).any{raw[it].toInt() !in 48..57})return null
 val tag=raw.copyOfRange(i,i+2).decodeToString()
 val len=raw.copyOfRange(i+2,i+4).decodeToString()
 if(!tag.matches(Regex("[0-9]{2}")) || !len.matches(Regex("[0-9]{2}")) || !seen.add(tag)) return null
 i+=4; val n=len.toInt()
 if(n==0 || n>raw.size-i) return null
 val value=try{raw.copyOfRange(i,i+n).decodeToString(throwOnInvalidSequence=true)}catch(_:Exception){return null}
 fields.add(PixField(tag,value)); i+=n
 }
 return fields
}