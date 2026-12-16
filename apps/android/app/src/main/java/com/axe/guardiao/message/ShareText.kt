package com.axe.guardiao.message
import android.content.Intent
fun sharedText(intent:Intent):String? {
 if(intent.action!=Intent.ACTION_SEND || !acceptsSharedMime(intent.type))return null
 return intent.getCharSequenceExtra(Intent.EXTRA_TEXT)?.toString()?.takeIf { com.axe.guardiao.domain.validateSharedInput(it) }
}