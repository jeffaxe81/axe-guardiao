package com.axe.guardiao.telephony
import com.axe.guardiao.reputation.ReputationCache
object ScreeningRuntime {
 val cache=ReputationCache()
 val policy=ScreeningPolicy(cache)
}