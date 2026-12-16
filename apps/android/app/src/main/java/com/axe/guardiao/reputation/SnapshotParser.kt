package com.axe.guardiao.reputation
import org.json.JSONObject
import com.axe.guardiao.domain.*
fun parseSnapshot(bytes:ByteArray,now:Long):SignedSnapshot {
 require(bytes.size in 1..2000000)
 val j=JSONObject(bytes.decodeToString(throwOnInvalidSequence=true));val version=j.getLong("version");val expiry=j.getLong("expiresAt")
 require(version>0 && validCacheWindow(now,expiry,86400000L))
 val a=j.getJSONArray("entries");require(acceptableSnapshotSize(a.length()))
 val entries=(0 until a.length()).map{i->val e=a.getJSONObject(i);ReputationEntry(e.getString("number"),Assessment(classifyScore(e.getInt("score").also{require(it in 0..100)})),expiry)}
 require(entries.all{validSnapshotEntry(it,now,86400000L)} && entries.map{it.e164}.toSet().size==entries.size)
 return SignedSnapshot(version,expiry,entries)
}