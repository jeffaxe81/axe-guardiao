package com.axe.guardiao.reputation
import com.axe.guardiao.telephony.PhoneNormalizer
import com.axe.guardiao.domain.*
class NumberLookup(private val normalizer:PhoneNormalizer,private val store:ReputationStore){
 suspend fun lookup(raw:String,now:Long):Assessment {val n=normalizer.normalize(raw)?:return Assessment(Risk.UNKNOWN);return store.lookup(n,now)}
}