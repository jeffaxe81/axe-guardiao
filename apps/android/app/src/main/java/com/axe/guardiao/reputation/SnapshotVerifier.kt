package com.axe.guardiao.reputation
import java.security.PublicKey
import java.security.Signature
class SnapshotVerifier(private val pinnedKey:PublicKey){
 fun verify(payload:ByteArray,signature:ByteArray):Boolean{
 if(pinnedKey.algorithm!="EC")return false
 if(payload.size !in 1..2_000_000 || signature.size !in 1..512)return false
 return try{Signature.getInstance("SHA256withECDSA").run{initVerify(pinnedKey);update(payload);verify(signature)}}catch(_:Exception){false}
 }
}