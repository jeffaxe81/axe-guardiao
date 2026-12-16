package com.axe.guardiao.domain
import java.util.UUID
fun newFamilyContact(name:String,e164:String,confirmed:Boolean):FamilyContact? {
 val clean=name.trim()
 if(!confirmed || clean.length !in 1..80 || clean.any{it.isISOControl()})return null
 val contact=FamilyContact(UUID.randomUUID().toString(),clean,e164,true)
 return contact.takeIf(::dialableContact)
}