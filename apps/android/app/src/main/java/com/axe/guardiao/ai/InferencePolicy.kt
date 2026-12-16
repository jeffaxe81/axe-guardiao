package com.axe.guardiao.ai
import com.axe.guardiao.domain.*
fun advisoryRisk(score:Float?):Risk=when{score==null || !score.isFinite() || score !in 0f..1f->Risk.UNKNOWN;score>=0.9f->Risk.HIGH;score>=0.6f->Risk.MODERATE;else->Risk.UNKNOWN}