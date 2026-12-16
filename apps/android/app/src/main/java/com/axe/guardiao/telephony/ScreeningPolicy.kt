package com.axe.guardiao.telephony
import com.axe.guardiao.domain.*
import com.axe.guardiao.reputation.ReputationCache
class ScreeningPolicy(private val cache: ReputationCache) {
 fun assess(number:String?,trusted:Boolean?,consent:ProtectionConsent,now:Long):CallDecision {
 if(number==null) return CallDecision.ALLOW
 return conservativeDecision(trusted,consent,cache.local(number,now))
 }
}