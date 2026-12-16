package com.axe.guardiao.security
import java.security.KeyFactory
import java.security.PublicKey
import java.security.spec.X509EncodedKeySpec
fun decodeEcPublicKey(bytes:ByteArray):PublicKey {require(bytes.size in 64..512);return KeyFactory.getInstance("EC").generatePublic(X509EncodedKeySpec(bytes))}
