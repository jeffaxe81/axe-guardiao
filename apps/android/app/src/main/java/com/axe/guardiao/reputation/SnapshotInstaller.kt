package com.axe.guardiao.reputation
import com.axe.guardiao.storage.EncryptedRecordStore
class SnapshotInstaller(private val verifier:SnapshotVerifier,private val versions:EncryptedRecordStore,private val cache:ReputationCache){
 @Synchronized fun install(payload:ByteArray,signature:ByteArray,now:Long):Boolean {
 if(payload.size !in 1..2000000 || signature.size !in 1..512)return false
 if(now<=0)return false
 val copy=payload.copyOf()
 if(!verifier.verify(copy,signature.copyOf()))return false
 val installedAt=maxOf(now,System.currentTimeMillis())
 val snapshot=try{parseSnapshot(copy,installedAt)}catch(_:Exception){return false}
 val previous=try{versions.read()?.let{bytes->try{bytes.decodeToString(throwOnInvalidSequence=true).toLong().also{require(it>0)}}finally{bytes.fill(0)}}?:0L}catch(_:Exception){return false}
 if(!newerSnapshot(snapshot.version,previous) || snapshot.expiresAt<=System.currentTimeMillis())return false
 try{versions.write(snapshot.version.toString().encodeToByteArray())}catch(_:Exception){return false}
 try{cache.replace(snapshot.entries, SnapshotClock(installedAt))}catch(_:Exception){cache.clear();return false}
 return true
 }
}