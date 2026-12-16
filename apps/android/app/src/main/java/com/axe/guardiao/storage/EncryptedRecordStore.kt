package com.axe.guardiao.storage
import android.content.Context
import android.util.AtomicFile
import com.axe.guardiao.security.KeystoreCipher
import java.io.File
class EncryptedRecordStore(context:Context,private val cipher:KeystoreCipher,private val name:String){
 init{require(name.matches(Regex("[a-z0-9_-]{1,48}")))}
 private val file=AtomicFile(File(context.noBackupFilesDir,name+".enc"))
 private val aad=("record-v1:"+name).encodeToByteArray()
 @Synchronized fun read():ByteArray? {if(!file.baseFile.exists() && !File(file.baseFile.path+".bak").exists())return null;return cipher.decrypt(file.readFully(),aad)}
 @Synchronized fun write(value:ByteArray){require(value.size<=65536);val encrypted=cipher.encrypt(value,aad);val stream=file.startWrite();try{stream.write(encrypted);file.finishWrite(stream)}catch(e:Exception){file.failWrite(stream);throw e}}
 @Synchronized fun clear(){file.delete()}
}