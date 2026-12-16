package com.axe.guardiao.reputation
data class SignedSnapshot(val version:Long,val expiresAt:Long,val entries:List<ReputationEntry>)