package com.axe.guardiao.ai
import java.security.MessageDigest
fun verifyModel(bytes:ByteArray,manifest:ModelManifest):Boolean = manifest.valid() && bytes.size.toLong()==manifest.size && MessageDigest.getInstance("SHA-256").digest(bytes).joinToString(""){(it.toInt() and 255).toString(16).padStart(2,'0')}==manifest.sha256