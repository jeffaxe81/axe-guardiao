package com.axe.guardiao.ai
import ai.onnxruntime.*
class OnnxSession(bytes:ByteArray,manifest:ModelManifest):AutoCloseable {
 private val env=OrtEnvironment.getEnvironment()
 private val session:OrtSession
 private val input=manifest.inputName
 private val output=manifest.outputName
 init { require(verifyModel(bytes,manifest));session=OrtSession.SessionOptions().use{env.createSession(bytes,it)} }
 @Synchronized fun score(features:FloatArray):Float? {
 require(features.size==6 && features.all{it.isFinite()})
 return OnnxTensor.createTensor(env,arrayOf(features)).use{tensor->session.run(mapOf(input to tensor)).use{result->
 val value=result.get(output).orElse(null)?.value as? Array<*>;val row=value?.singleOrNull() as? FloatArray;row?.singleOrNull()?.takeIf{it.isFinite() && it in 0f..1f}
 }}
 }
 @Synchronized override fun close(){session.close()}
}