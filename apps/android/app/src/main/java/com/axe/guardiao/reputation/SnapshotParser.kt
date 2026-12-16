package com.axe.guardiao.reputation
import org.json.JSONObject
import com.axe.guardiao.domain.*
fun parseSnapshot(bytes:ByteArray,now:Long):SignedSnapshot {
 require(now>0 && bytes.size in 1..2000000)
 val j=JSONObject(bytes.decodeToString(throwOnInvalidSequence=true));require(j.keys().asSequence().toSet()==setOf("version","expiresAt","entries"));val version=exactLong(j,"version");val expiry=exactLong(j,"expiresAt")
 require(version>0 && validCacheWindow(now,expiry,86400000L))
 val a=j.getJSONArray("entries");require(acceptableSnapshotSize(a.length()))
 val entries=(0 until a.length()).map{i->val e=a.getJSONObject(i);require(e.keys().asSequence().toSet()==setOf("number","score"));ReputationEntry((e.get("number") as? String ?: error("Invalid number")),Assessment(classifyScore(exactLong(e,"score").also{require(it in 0L..100L)}.toInt())),expiry)}
 require(entries.all{validSnapshotEntry(it,now,86400000L)} && entries.map{it.e164}.toSet().size==entries.size)
 return SignedSnapshot(version,expiry,entries)
}
private fun exactLong(j:JSONObject,key:String):Long=when(val v=j.get(key)){is Int->v.toLong();is Long->v;else->error("Invalid integer")}
