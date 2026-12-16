package com.axe.guardiao.security
import java.security.KeyStore
fun eventKeyAvailable():Boolean = try{KeyStore.getInstance("AndroidKeyStore").apply{load(null)}.containsAlias("axe.guardiao.event.v1")}catch(_:Exception){false}