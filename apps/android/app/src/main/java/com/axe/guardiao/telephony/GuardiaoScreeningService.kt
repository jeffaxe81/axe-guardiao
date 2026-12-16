package com.axe.guardiao.telephony
import android.telecom.Call
import android.telecom.CallScreeningService
import android.os.Build
import com.axe.guardiao.domain.CallDecision
class GuardiaoScreeningService : CallScreeningService() {
 override fun onScreenCall(details:Call.Details){
 if(Build.VERSION.SDK_INT>=29 && details.callDirection!=Call.Details.DIRECTION_INCOMING)return
 val started=android.os.SystemClock.elapsedRealtime()
 val decision=try{
 val raw=details.handle?.takeIf{it.scheme=="tel"}?.schemeSpecificPart
 val number=raw?.let{PhoneNormalizer().normalize(it)}
 val state=ScreeningRegistry.current()
 ScreeningRuntime.policy.assess(number,number?.let(state::trusted),state.consent,System.currentTimeMillis())
 }catch(_:Exception){CallDecision.ALLOW}
 // No automatic blocking until verified evidence and consent are wired.
 val block=false
 respondToCall(details,CallResponse.Builder().setDisallowCall(block).setRejectCall(block).build())
 }
}