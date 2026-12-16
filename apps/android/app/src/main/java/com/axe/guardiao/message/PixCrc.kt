package com.axe.guardiao.message
fun pixCrc(bytes: ByteArray): String {
 var crc=0xffff
 for(b in bytes){crc=crc xor ((b.toInt() and 255) shl 8); repeat(8){crc=if(crc and 0x8000 != 0) ((crc shl 1) xor 0x1021) and 0xffff else (crc shl 1) and 0xffff}}
 return crc.toString(16).uppercase().padStart(4,'0')
}