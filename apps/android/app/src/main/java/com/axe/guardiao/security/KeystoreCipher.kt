package com.axe.guardiao.security
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

class KeystoreCipher {
    private val alias = "axe.guardiao.event.v1"
    private companion object { val keyLock=Any() }
    private fun key(create: Boolean): SecretKey = synchronized(keyLock) {
        val store = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (store.getKey(alias, null) as? SecretKey)?.let { check(it.algorithm.equals("AES",true)){"Unexpected key algorithm"};return@synchronized it }
        check(!store.containsAlias(alias)) { "Unexpected key type" }
        check(create) { "Encryption key unavailable" }
        KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore").apply {
            init(KeyGenParameterSpec.Builder(alias, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM).setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setRandomizedEncryptionRequired(true).setKeySize(256).build())
        }.generateKey()
    }
    fun encrypt(plain: ByteArray, aad: ByteArray): ByteArray {
        require(plain.size<=65536 && aad.size in 1..1024)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key(true)); cipher.updateAAD(aad)
        check(cipher.iv.size == 12)
        return cipher.iv + cipher.doFinal(plain)
    }
    fun decrypt(payload: ByteArray, aad: ByteArray): ByteArray {
        require(payload.size in 28..65564 && aad.size in 1..1024)
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, key(false), GCMParameterSpec(128, payload.copyOfRange(0,12)))
        cipher.updateAAD(aad)
        return cipher.doFinal(payload,12,payload.size-12)
    }
}
