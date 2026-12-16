package com.axe.guardiao.camera
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import java.util.concurrent.atomic.AtomicBoolean
class QrFrameAnalyzer(private val onResult:(String)->Unit):ImageAnalysis.Analyzer {
 private val delivered=AtomicBoolean(false)
 private val decoder=QrDecoder()
 override fun analyze(image:ImageProxy){
  val result=try{
   if(delivered.get())null else copyLuma(image)?.let{bytes->try{decoder.decode(bytes,image.width,image.height)}finally{bytes.fill(0)}}
  }catch(_:RuntimeException){null}finally{image.close()}
  if(result!=null && acceptedQrPayload(result) && delivered.compareAndSet(false,true)){
   try{onResult(result)}catch(_:RuntimeException){delivered.set(false)}
  }
 }
}
