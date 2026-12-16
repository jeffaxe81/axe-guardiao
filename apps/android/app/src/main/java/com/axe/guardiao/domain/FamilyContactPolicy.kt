package com.axe.guardiao.domain
fun dialableContact(contact:FamilyContact):Boolean = contact.authorized && contact.e164.matches(Regex("^\\+[1-9][0-9]{6,14}$"))