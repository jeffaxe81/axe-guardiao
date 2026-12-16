package com.axe.guardiao.telephony
import com.axe.guardiao.domain.ProtectionConsent
data class ScreeningState(val consent:ProtectionConsent=ProtectionConsent(),val trustedNumbers:Set<String> = emptySet(),val trustedRegistryComplete:Boolean=false) {
 fun trusted(number:String):Boolean? = if(number in trustedNumbers) true else if(trustedRegistryComplete) false else null
}