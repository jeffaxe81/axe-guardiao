package com.axe.guardiao.message
fun hasValidPixStructure(text: String): Boolean {
 if(text.length !in 8..4096 || text.any{it.isISOControl()})return false
 val raw=try{text.encodeToByteArray(throwOnInvalidSequence=true)}catch(_:java.nio.charset.CharacterCodingException){return false}
 val fields=parsePixFields(raw) ?: return false
 val map=fields.associate { it.tag to it.value }
 if(fields.firstOrNull()?.tag!="00" || map["00"]!="01" || map["53"]!="986" || map["58"]!="BR" || fields.lastOrNull()?.tag!="63") return false
 if(!text.takeLast(8).matches(Regex("6304[0-9A-Fa-f]{4}"))) return false
 val gui=fields.filter { it.tag.toInt() in 26..51 }.any { f->parsePixFields(f.value.encodeToByteArray())?.any { it.tag=="00" && it.value.equals("br.gov.bcb.pix",true) }==true }
 return gui && pixCrc(raw.copyOf(raw.size-4)).equals(map["63"],true)
}