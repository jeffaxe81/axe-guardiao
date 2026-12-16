package com.axe.guardiao.ai
import com.axe.guardiao.message.*
fun fraudFeatures(text:String):FloatArray {
 require(com.axe.guardiao.domain.validateSharedInput(text))
 val signals=textSignals(text);val urls=extractUrls(text)
 return floatArrayOf(if("urgencia" in signals)1f else 0f,if("credenciais" in signals)1f else 0f,if("pagamento" in signals)1f else 0f,if("identidade" in signals)1f else 0f,urls.distinct().size.coerceAtMost(20)/20f,if(impersonationSignals(text))1f else 0f)
}