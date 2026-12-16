package com.axe.guardiao.ai
import com.axe.guardiao.domain.*
class UnavailableInference:ModelInference { override suspend fun classify(text:String)=Assessment(Risk.UNKNOWN) }