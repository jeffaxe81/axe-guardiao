package com.axe.guardiao.domain
fun conservativeDecision(knownTrusted: Boolean?, consent: ProtectionConsent, assessment: Assessment): CallDecision =
    if (knownTrusted != false) CallDecision.ALLOW else decideCall(false,consent.automaticBlocking,assessment)
