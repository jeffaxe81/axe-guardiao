package com.axe.guardiao.storage
import com.axe.guardiao.domain.*
class LocalFamilyRepository(private val contacts:FamilyContactStore,private val consents:ConsentStore){
 @Synchronized fun save(contact:FamilyContact){require(dialableContact(contact) && validContactName(contact.displayName) && contact.id.length==36 && java.util.UUID.fromString(contact.id).toString()==contact.id);consents.save(PrivacyConsent(ConsentPurpose.LOCAL_FAMILY_CONTACT,false,System.currentTimeMillis(),LOCAL_CONTACT_POLICY_VERSION));contacts.save(contact);consents.save(PrivacyConsent(ConsentPurpose.LOCAL_FAMILY_CONTACT,true,System.currentTimeMillis(),LOCAL_CONTACT_POLICY_VERSION))}
 @Synchronized fun read():FamilyContact? {if(!validConsent(consents.read(ConsentPurpose.LOCAL_FAMILY_CONTACT),ConsentPurpose.LOCAL_FAMILY_CONTACT,LOCAL_CONTACT_POLICY_VERSION,System.currentTimeMillis()))return null;return contacts.read()?.takeIf(::dialableContact)}
 @Synchronized fun remove(){consents.save(PrivacyConsent(ConsentPurpose.LOCAL_FAMILY_CONTACT,false,System.currentTimeMillis(),LOCAL_CONTACT_POLICY_VERSION));contacts.clear()}
}