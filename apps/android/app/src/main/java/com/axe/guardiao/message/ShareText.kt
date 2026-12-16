package com.axe.guardiao.message
import android.content.Intent
fun sharedText(intent:Intent):String? {
 if(intent.action!=Intent.ACTION_SEND || !acceptsSharedMime(intent.type))return null
 return boundedSharedText(intent.getCharSequenceExtra(Intent.EXTRA_TEXT))
}