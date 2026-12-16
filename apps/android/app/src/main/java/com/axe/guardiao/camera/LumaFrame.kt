package com.axe.guardiao.camera
import androidx.camera.core.ImageProxy
fun copyLuma(image:ImageProxy):ByteArray? {
 val w=image.width;val h=image.height
 if(!validFrameDimensions(w,h))return null
 val p=image.planes.firstOrNull()?:return null
 if(p.rowStride<=0 || p.pixelStride<=0 || (w-1L)*p.pixelStride>=p.rowStride)return null
 val b=p.buffer.duplicate();val start=b.position();val last=start.toLong()+(h-1L)*p.rowStride+(w-1L)*p.pixelStride
 if(last<start || last>=b.limit())return null
 return ByteArray(w*h){i->b.get(start+(i/w)*p.rowStride+(i%w)*p.pixelStride)}
}