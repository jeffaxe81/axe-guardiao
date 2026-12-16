package com.axe.guardiao.ai
import com.axe.guardiao.domain.*
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
class OnnxInference(private val session:OnnxSession):ModelInference {
 override suspend fun classify(text:String):Assessment=withContext(Dispatchers.Default){
 if(!validateSharedInput(text)) Assessment(Risk.UNKNOWN) else { kotlinx.coroutines.currentCoroutineContext().ensureActive(); val features=fraudFeatures(text);try{val score=session.score(features);kotlinx.coroutines.currentCoroutineContext().ensureActive();Assessment(advisoryRisk(score))}finally{features.fill(0f)} }
 }
}