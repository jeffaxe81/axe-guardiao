package com.axe.guardiao.message
fun boundedSharedText(value:CharSequence?):String?=value?.takeIf{it.length in 1..16384}?.toString()?.takeIf{com.axe.guardiao.domain.validateSharedInput(it)}