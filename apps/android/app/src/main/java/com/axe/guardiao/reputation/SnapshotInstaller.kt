package com.axe.guardiao.reputation
import com.axe.guardiao.storage.EncryptedRecordStore
class SnapshotInstaller(private val verifier:SnapshotVerifier,private val versions:EncryptedRecordStore,private val cache:ReputationCache){
 @Synchronized fun install(payload:ByteArray,signature:ByteArray,now:Long):Boolean {
 val copy=payload.copyOf()
 if(!verifier.verify(copy,signature.copyOf()))return false
 val snapshot=parseSnapshot(copy,now)
 val previous=versions.read()?.decodeToString()?.toLong()?:0L
 if(!newerSnapshot(snapshot.version,previous))return false
 versions.write(snapshot.version.toString().encodeToByteArray())
 cache.replace(snapshot.entries)
 return true
 }
}