package com.axe.guardiao.domain

enum class Risk { UNKNOWN, LOW, MODERATE, HIGH, CRITICAL }
enum class CallDecision { ALLOW, WARN, BLOCK }
data class Assessment(val risk: Risk, val corroborated: Boolean = false)
fun decideCall(trusted: Boolean, authorized: Boolean, assessment: Assessment): CallDecision = when {
    trusted -> CallDecision.ALLOW
    authorized && assessment.corroborated && assessment.risk == Risk.CRITICAL -> CallDecision.BLOCK
    assessment.risk == Risk.HIGH || assessment.risk == Risk.CRITICAL -> CallDecision.WARN
    else -> CallDecision.ALLOW
}
