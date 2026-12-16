package com.axe.guardiao.message
fun sharePreview(value:String?):String?=value?.takeIf{com.axe.guardiao.domain.validateSharedInput(it)}