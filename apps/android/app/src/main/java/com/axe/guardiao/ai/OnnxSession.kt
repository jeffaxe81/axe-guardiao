package com.axe.guardiao.ai
import ai.onnxruntime.*
class OnnxSession(bytes:ByteArray,manifest:ModelManifest):AutoCloseable {
 private val env=OrtEnvironment.getEnvironment()
 private val session:OrtSession
 private var closed=false
 private val input=manifest.inputName
 private val output=manifest.outputName
 init { require(manifest.valid() && bytes.size.toLong()==manifest.size); val copy=bytes.copyOf(); try { require(verifyModel(copy,manifest));session=OrtSession.SessionOptions().use{env.createSession(copy,it)} } finally {copy.fill(0)} }
 @Synchronized fun score(features:FloatArray):Float? {
 check(!closed)
 require(features.size==6 && features.all{it.isFinite() && it in 0f..1f})
 return OnnxTensor.createTensor(env,arrayOf(features.copyOf())).use{tensor->session.run(mapOf(input to tensor)).use{result->
 val value=result.get(output).orElse(null)?.value as? Array<*>;val row=value?.singleOrNull() as? FloatArray;row?.singleOrNull()?.takeIf{it.isFinite() && it in 0f..1f}
 }}
 }
 @Synchronized override fun close(){if(!closed){closed=true;session.close()}}
}