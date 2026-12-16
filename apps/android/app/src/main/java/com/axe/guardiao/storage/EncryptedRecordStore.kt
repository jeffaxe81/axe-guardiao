package com.axe.guardiao.storage
import android.content.Context
import android.util.AtomicFile
import com.axe.guardiao.security.KeystoreCipher
import com.axe.guardiao.security.MAX_ENCRYPTED_RECORD_BYTES
import com.axe.guardiao.security.validEncryptedRecordSize
import java.io.File
class EncryptedRecordStore(context:Context,private val cipher:KeystoreCipher,name:String){
 init{require(name.matches(Regex("[a-z0-9_-]{1,48}")))}
 private val file=AtomicFile(File(context.noBackupFilesDir,name+".enc"))
 private val aad=("record-v1:"+name).encodeToByteArray()
 private fun checkPaths(){check(listOf(file.baseFile,File(file.baseFile.path+".bak"),File(file.baseFile.path+".new")).none{java.nio.file.Files.isSymbolicLink(it.toPath())}){"Unexpected record file link"}}
 private fun exists()=file.baseFile.exists() || File(file.baseFile.path+".bak").exists()
 private fun incomplete()=File(file.baseFile.path+".new").exists()
 private companion object { val lock=Any() }
 fun read():ByteArray? = synchronized(lock) {
  checkPaths()
  if(!exists()){check(!incomplete()){"Incomplete record"};return@synchronized null}
  val buffer=ByteArray(MAX_ENCRYPTED_RECORD_BYTES+1)
  try {
   val n=file.openRead().use{input->var count=0;while(count<buffer.size){val got=input.read(buffer,count,buffer.size-count);if(got<0)break;check(got>0);count+=got};count}
   require(validEncryptedRecordSize(n.toLong()))
   val encrypted=buffer.copyOf(n)
   try{cipher.decrypt(encrypted,aad)}finally{encrypted.fill(0)}
  }finally{buffer.fill(0)}
 }
 fun write(value:ByteArray)=synchronized(lock){
  require(value.size<=65536)
  read()?.fill(0)
  val copy=value.copyOf()
  try{
  val encrypted=cipher.encrypt(copy,aad)
  try{
   val stream=file.startWrite()
   try{stream.write(encrypted);file.finishWrite(stream)}catch(e:Exception){file.failWrite(stream);throw e}
   val verified=read()?:error("Record missing after write")
   try{check(verified.contentEquals(copy)){"Record verification failed"}}finally{verified.fill(0)}
  }finally{encrypted.fill(0)}
  }finally{copy.fill(0)}
 }
 fun clear()=synchronized(lock){checkPaths();file.delete();check(!exists() && !incomplete()){"Record deletion failed"}}
}
