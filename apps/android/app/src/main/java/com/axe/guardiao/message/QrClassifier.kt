package com.axe.guardiao.message
enum class QrKind { PIX_STRUCTURE, URL, OTHER, INVALID }
fun classifyQr(text:String): QrKind = when {
 !com.axe.guardiao.domain.validateSharedInput(text)->QrKind.INVALID
 hasValidPixStructure(text)->QrKind.PIX_STRUCTURE
 text.startsWith("000201")->QrKind.INVALID
 text.startsWith("https://",true)||text.startsWith("http://",true)->if("url_invalida" in urlSignals(text) || "url_longa" in urlSignals(text))QrKind.INVALID else QrKind.URL
 else->QrKind.OTHER
}