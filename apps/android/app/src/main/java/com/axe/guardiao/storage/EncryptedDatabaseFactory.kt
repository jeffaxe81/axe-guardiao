package com.axe.guardiao.storage
import android.content.Context
import androidx.room.Room
import com.axe.guardiao.security.DatabaseKey
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory
class EncryptedDatabaseFactory(private val context: Context, private val keys: DatabaseKey) {
    fun create(): GuardiaoDatabase {
        System.loadLibrary("sqlcipher")
        val key = keys.load()
        // Factory retains the passphrase for lazy opening; do not clear it before open.
        return try { Room.databaseBuilder(context.applicationContext, GuardiaoDatabase::class.java, "guardiao.db")
            .openHelperFactory(SupportOpenHelperFactory(key)).build() } catch(e:Throwable){key.fill(0);throw e}
    }
}
