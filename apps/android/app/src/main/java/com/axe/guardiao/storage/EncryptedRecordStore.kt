package com.axe.guardiao.storage
import android.content.Context
import android.util.AtomicFile
import com.axe.guardiao.security.KeystoreCipher
import java.io.File
class EncryptedRecordStore(context:Context,private val cipher:KeystoreCipher,private val name:String){
 init{require(name.matches(Regex("[a-z0-9_-]{1,48}")))}
 private val file=AtomicFile(File(context.noBackupFilesDir,name+".enc"))
 private val aad=("record-v1:"+name).encodeToByteArray()
 @Synchronized fun read():ByteArray? {if(!file.baseFile.exists() && !File(file.baseFile.path+".bak").exists()){check(!File(file.baseFile.path+".new").exists()){"Incomplete record"};return null};val encrypted=file.openRead().use { input -> val bytes=ByteArray(com.axe.guardiao.security.MAX_ENCRYPTED_RECORD_BYTES+1);var n=0;while(n<bytes.size){val count=input.read(bytes,n,bytes.size-n);if(count<=0)break;n+=count};require(com.axe.guardiao.security.validEncryptedRecordSize(n.toLong()));bytes.copyOf(n).also{bytes.fill(0)} };return try{cipher.decrypt(encrypted,aad)}finally{encrypted.fill(0)}}
 @Synchronized fun write(value:ByteArray){require(value.size<=65536);if(file.baseFile.exists() || File(file.baseFile.path+".bak").exists()){val existing=read();check(existing!=null);existing.fill(0)};val encrypted=cipher.encrypt(value,aad);val stream=file.startWrite();try{stream.write(encrypted);file.finishWrite(stream)}catch(e:Exception){file.failWrite(stream);throw e}finally{encrypted.fill(0)}}
 @Synchronized fun clear(){file.delete()}
}