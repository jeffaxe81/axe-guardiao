package com.axe.guardiao.message
import com.axe.guardiao.domain.*
class LocalMessageAnalyzer : MessageAnalyzer {
 override suspend fun analyze(input: SharedInput): Assessment {
 val text=when(input){is SharedInput.Text->input.value;is SharedInput.Qr->input.payload}
 if(!validateSharedInput(text)) return Assessment(Risk.UNKNOWN)
 val signals=textSignals(text) + if(impersonationSignals(text)) setOf("identidade_suspeita") else emptySet()
 val urls=extractUrls(text).flatMap(::urlSignals).toSet()
 return Assessment(when {
 signals.size>=3 || ("credenciais" in signals && "pagamento" in signals) || ("credenciais" in signals && "credenciais_url" in urls) -> Risk.HIGH
 signals.size>=2 || urls.isNotEmpty() -> Risk.MODERATE
 else -> Risk.UNKNOWN
 })
 }
}