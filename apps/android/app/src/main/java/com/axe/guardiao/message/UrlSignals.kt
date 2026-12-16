package com.axe.guardiao.message
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
fun urlSignals(raw: String): Set<String> {
 if(raw.length > 2048) return setOf("url_longa")
 return buildSet {
 if(raw.any{it.isISOControl() || Character.getType(it)==Character.FORMAT.toInt()}) add("caracteres_controle")
 if(raw.contains(92.toChar())) add("barra_invertida")
 val url=raw.toHttpUrlOrNull()
 if(url==null){add("url_invalida");return@buildSet}
 if(!url.isHttps) add("sem_https")
 if(url.username.isNotEmpty() || url.password.isNotEmpty()) add("credenciais_url")
 if(url.host.split('.').any { it.startsWith("xn--") }) add("dominio_internacionalizado")
 if(url.host.contains(':') || url.host.matches(Regex("[0-9.]+"))) add("endereco_ip")
 }
}