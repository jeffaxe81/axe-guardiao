package com.axe.guardiao.camera
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import java.util.concurrent.atomic.AtomicBoolean
class QrFrameAnalyzer(private val onResult:(String)->Unit):ImageAnalysis.Analyzer {
 private val delivered=AtomicBoolean(false)
 private val decoder=QrDecoder()
 override fun analyze(image:ImageProxy){
 try{if(!delivered.get()){val bytes=copyLuma(image);if(bytes!=null){try{val result=decoder.decode(bytes,image.width,image.height);if(result!=null && acceptedQrPayload(result) && delivered.compareAndSet(false,true))onResult(result)}finally{bytes.fill(0)}}}}catch(_:RuntimeException){ /* discard malformed frame */ }finally{image.close()}
 }
}