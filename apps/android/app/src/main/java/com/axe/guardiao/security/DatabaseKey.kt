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
        check(listOf(file.baseFile,File(file.baseFile.path+".bak"),File(file.baseFile.path+".new")).none{java.nio.file.Files.isSymbolicLink(it.toPath())}){"Unexpected key file link"}
        if (file.baseFile.exists() || File(file.baseFile.path + ".bak").exists()) return@synchronized readExisting(file,aad)
        check(!File(file.baseFile.path + ".new").exists()) { "Incomplete key write" }
        check(!databaseArtifactsExist(context.getDatabasePath("guardiao.db"))) { "Database key missing" }
        val key = ByteArray(32).also { SecureRandom().nextBytes(it) }
        try {
            val wrapped = cipher.encrypt(key, aad)
            try {
                val stream = file.startWrite()
                try { stream.write(wrapped); file.finishWrite(stream) } catch (e: Exception) { file.failWrite(stream); throw e }
                check(file.baseFile.exists()) { "Key write failed" }
                val persisted=readExisting(file,aad)
                try {check(persisted.contentEquals(key))}finally{persisted.fill(0)}
            } finally {wrapped.fill(0)}
            key
        } catch (e: Throwable) { key.fill(0); throw e }
    }
    private fun readExisting(file:AtomicFile,aad:ByteArray):ByteArray {
        val wrapped=ByteArray(60)
        try {
            file.openRead().use { input -> java.io.DataInputStream(input).readFully(wrapped); require(input.read()==-1) }
            return cipher.decrypt(wrapped,aad).also { if(it.size!=32){it.fill(0);error("Invalid database key size")} }
        } finally { wrapped.fill(0) }
    }
}
