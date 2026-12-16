package com.axe.guardiao.camera
fun validFrameDimensions(width:Int,height:Int)=width in 1..4096 && height in 1..4096 && width.toLong()*height<=16_777_216