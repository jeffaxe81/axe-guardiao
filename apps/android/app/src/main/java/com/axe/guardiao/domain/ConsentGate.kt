package com.axe.guardiao.domain
fun canSendFamilyAlert(consent:ProtectionConsent,recipientAuthorized:Boolean)=consent.familyAlerts && recipientAuthorized
