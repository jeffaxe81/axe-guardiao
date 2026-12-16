package com.axe.guardiao.telephony
import android.telecom.Call
import android.telecom.CallScreeningService
class GuardiaoScreeningService : CallScreeningService() {
    override fun onScreenCall(details: Call.Details) {
        // No verified local reputation or consent integration yet. Always allow.
        respondToCall(details, CallResponse.Builder().setDisallowCall(false).build())
    }
}
