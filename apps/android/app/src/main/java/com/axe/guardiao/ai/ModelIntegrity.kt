package com.axe.guardiao.ai
import java.security.MessageDigest
fun verifyModel(bytes:ByteArray,manifest:ModelManifest):Boolean = manifest.valid() && bytes.size.toLong()==manifest.size && MessageDigest.getInstance("SHA-256").digest(bytes).joinToString(""){"%02x".format(it.toInt() and 255)}==manifest.sha256