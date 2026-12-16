package com.axe.guardiao.message
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
fun urlSignals(raw: String): Set<String> {
 if(raw.length > 2048) return setOf("url_longa")
 val url=raw.toHttpUrlOrNull() ?: return setOf("url_invalida")
 return buildSet {
 if(raw.any{it.isISOControl() || Character.getType(it)==Character.FORMAT.toInt()}) add("caracteres_controle")
 if(raw.contains(92.toChar())) add("barra_invertida")
 if(!url.isHttps) add("sem_https")
 if(url.username.isNotEmpty() || url.password.isNotEmpty()) add("credenciais_url")
 if(url.host.split('.').any { it.startsWith("xn--") }) add("dominio_internacionalizado")
 if(url.host.contains(':') || url.host.matches(Regex("[0-9.]+"))) add("endereco_ip")
 }
}