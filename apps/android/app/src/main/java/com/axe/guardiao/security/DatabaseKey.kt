package com.axe.guardiao.security
import android.content.Context
import android.util.AtomicFile
import java.io.File
import java.security.SecureRandom
class DatabaseKey(private val context: Context, private val cipher: KeystoreCipher) {
    private companion object { val lock=Any() }
    fun load(): ByteArray = synchronized(lock) {
        val file = AtomicFile(File(context.noBackupFilesDir, "db-key.v1"))
        val aad = "guardiao-db-v1".encodeToByteArray()
        if (file.baseFile.exists() || File(file.baseFile.path + ".bak").exists()) { val wrapped=file.openRead().use { input -> ByteArray(60).also { bytes -> java.io.DataInputStream(input).readFully(bytes); require(input.read()==-1) } }; return@synchronized try { cipher.decrypt(wrapped,aad).also { if(it.size!=32){it.fill(0);error("Invalid database key size")} } } finally {wrapped.fill(0)} }
        check(!File(file.baseFile.path + ".new").exists()) { "Incomplete key write" }
        check(!databaseArtifactsExist(context.getDatabasePath("guardiao.db"))) { "Database key missing" }
        val key = ByteArray(32).also { SecureRandom().nextBytes(it) }
        try {
            val wrapped = cipher.encrypt(key, aad)
            try {
                val stream = file.startWrite()
                try { stream.write(wrapped); file.finishWrite(stream) } catch (e: Exception) { file.failWrite(stream); throw e }
                check(file.baseFile.exists()) { "Key write failed" }
                val persisted=load()
                try {check(persisted.contentEquals(key))}finally{persisted.fill(0)}
            } finally {wrapped.fill(0)}
            key
        } catch (e: Exception) { key.fill(0); throw e }
    }
}
