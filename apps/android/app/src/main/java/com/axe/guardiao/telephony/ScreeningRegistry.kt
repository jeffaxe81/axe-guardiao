package com.axe.guardiao.telephony
object ScreeningRegistry {
 @Volatile private var state=ScreeningState()
 fun current()=state
 fun revoke(){state=ScreeningState()}
 // No public mutation until authenticated consent and trusted registry are implemented.
}