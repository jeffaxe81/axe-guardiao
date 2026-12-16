package com.axe.guardiao.security
import java.security.KeyStore
fun eventKeyAvailable():Boolean = try{KeyStore.getInstance("AndroidKeyStore").apply{load(null)}.getKey("axe.guardiao.event.v1",null).let{it is javax.crypto.SecretKey && it.algorithm.equals("AES",true)}}catch(_:Exception){false}