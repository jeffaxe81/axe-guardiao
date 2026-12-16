package com.axe.guardiao.security
const val MAX_ENCRYPTED_RECORD_BYTES=65564
fun validEncryptedRecordSize(size:Long)=size in 28..MAX_ENCRYPTED_RECORD_BYTES.toLong()