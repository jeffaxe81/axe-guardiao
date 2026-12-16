package com.axe.guardiao.domain
enum class ConsentPurpose { LOCAL_FAMILY_CONTACT, REMOTE_ALERTS, AUTOMATIC_BLOCKING }
data class PrivacyConsent(val purpose:ConsentPurpose,val granted:Boolean,val recordedAt:Long,val policyVersion:Int=1)