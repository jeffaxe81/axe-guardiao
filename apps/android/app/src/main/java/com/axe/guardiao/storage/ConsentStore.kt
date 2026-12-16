package com.axe.guardiao.storage
import com.axe.guardiao.domain.*
import org.json.JSONObject
class ConsentStore(private val store:EncryptedRecordStore){
 @Synchronized fun read(purpose:ConsentPurpose):PrivacyConsent? {
 val bytes=store.read()?:return null
 try{val j=JSONObject(bytes.decodeToString(throwOnInvalidSequence=true)).optJSONObject(purpose.name)?:return null;return PrivacyConsent(purpose,j.get("granted") as? Boolean ?: error("Invalid consent"),when(val at=j.get("at")){is Int->at.toLong();is Long->at;else->error("Invalid timestamp")},(j.get("version") as? Int ?: error("Invalid policy version")))}finally{bytes.fill(0)}
 }
 @Synchronized fun save(consent:PrivacyConsent){
 require(consent.recordedAt>0 && consent.policyVersion>0)
 val previous=store.read();val j=try{if(previous==null)JSONObject() else JSONObject(previous.decodeToString(throwOnInvalidSequence=true))}finally{previous?.fill(0)}
 j.put(consent.purpose.name,JSONObject().put("granted",consent.granted).put("at",consent.recordedAt).put("version",consent.policyVersion))
 val bytes=j.toString().encodeToByteArray();try{store.write(bytes)}finally{bytes.fill(0)}
 }
}