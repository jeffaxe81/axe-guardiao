package com.axe.guardiao.camera
import com.google.zxing.*
import com.google.zxing.common.HybridBinarizer
class QrDecoder {
 fun decode(luma:ByteArray,width:Int,height:Int):String? {
 if(width !in 1..4096 || height !in 1..4096 || luma.size!=width*height)return null
 val source=PlanarYUVLuminanceSource(luma,width,height,0,0,width,height,false)
 return try { MultiFormatReader().decode(BinaryBitmap(HybridBinarizer(source)),mapOf(DecodeHintType.POSSIBLE_FORMATS to listOf(BarcodeFormat.QR_CODE))).text.takeIf { it.length<=16384 } } catch(_:ReaderException){null}
 }
}