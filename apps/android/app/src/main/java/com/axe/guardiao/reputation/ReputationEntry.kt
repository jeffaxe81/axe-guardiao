package com.axe.guardiao.reputation
import com.axe.guardiao.domain.Assessment
data class ReputationEntry(val e164: String, val assessment: Assessment, val expiresAtMillis: Long)
