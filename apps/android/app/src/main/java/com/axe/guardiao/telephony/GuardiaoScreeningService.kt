package com.axe.guardiao.telephony
import android.telecom.Call
import android.telecom.CallScreeningService
import android.os.Build
class GuardiaoScreeningService : CallScreeningService() {
 override fun onScreenCall(details:Call.Details){
 if(Build.VERSION.SDK_INT>=29 && details.callDirection!=Call.Details.DIRECTION_INCOMING)return
 // Until consent and verified evidence are integrated, respond immediately without blocking.
 respondToCall(details,CallResponse.Builder().setDisallowCall(false).build())
 }
}