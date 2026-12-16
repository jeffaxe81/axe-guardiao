package com.axe.guardiao.storage
import com.axe.guardiao.domain.FamilyContact
import org.json.JSONObject
class FamilyContactStore(private val store:EncryptedRecordStore){
 fun read():FamilyContact? {val bytes=store.read()?:return null;try{val j=JSONObject(bytes.decodeToString(throwOnInvalidSequence=true));return FamilyContact(j.get("id") as String,j.get("name") as String,j.get("number") as String,j.get("authorized") as Boolean).also{require(it.id.length==36 && java.util.UUID.fromString(it.id).toString()==it.id && com.axe.guardiao.domain.validContactName(it.displayName) && com.axe.guardiao.domain.dialableContact(it))}}finally{bytes.fill(0)}}
 fun save(contact:FamilyContact){require(contact.id.length==36 && java.util.UUID.fromString(contact.id).toString()==contact.id);require(com.axe.guardiao.domain.dialableContact(contact));require(com.axe.guardiao.domain.validContactName(contact.displayName));val bytes=JSONObject().put("id",contact.id).put("name",contact.displayName).put("number",contact.e164).put("authorized",contact.authorized).toString().encodeToByteArray();try{store.write(bytes)}finally{bytes.fill(0)}}
 fun clear()=store.clear()
}