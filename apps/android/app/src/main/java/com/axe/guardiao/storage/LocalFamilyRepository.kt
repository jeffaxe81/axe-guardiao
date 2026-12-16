package com.axe.guardiao.storage
import com.axe.guardiao.domain.*
class LocalFamilyRepository(private val contacts:FamilyContactStore,private val consents:ConsentStore){
 @Synchronized fun save(contact:FamilyContact){consents.save(PrivacyConsent(ConsentPurpose.LOCAL_FAMILY_CONTACT,false,System.currentTimeMillis()));contacts.save(contact);consents.save(PrivacyConsent(ConsentPurpose.LOCAL_FAMILY_CONTACT,true,System.currentTimeMillis()))}
 @Synchronized fun read():FamilyContact? {if(!validConsent(consents.read(ConsentPurpose.LOCAL_FAMILY_CONTACT),ConsentPurpose.LOCAL_FAMILY_CONTACT,1,System.currentTimeMillis()))return null;return contacts.read()?.takeIf(::dialableContact)}
 @Synchronized fun remove(){consents.save(PrivacyConsent(ConsentPurpose.LOCAL_FAMILY_CONTACT,false,System.currentTimeMillis()));contacts.clear()}
}