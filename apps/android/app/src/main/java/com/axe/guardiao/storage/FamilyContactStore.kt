package com.axe.guardiao.storage
import com.axe.guardiao.domain.FamilyContact
import org.json.JSONObject
class FamilyContactStore(private val store:EncryptedRecordStore){
 fun read():FamilyContact? {val bytes=store.read()?:return null;try{val j=JSONObject(bytes.decodeToString());return FamilyContact(j.getString("id"),j.getString("name"),j.getString("number"),j.getBoolean("authorized"))}finally{bytes.fill(0)}}
 fun save(contact:FamilyContact){require(com.axe.guardiao.domain.dialableContact(contact));require(contact.displayName.length in 1..80);val bytes=JSONObject().put("id",contact.id).put("name",contact.displayName).put("number",contact.e164).put("authorized",contact.authorized).toString().encodeToByteArray();try{store.write(bytes)}finally{bytes.fill(0)}}
 fun clear()=store.clear()
}