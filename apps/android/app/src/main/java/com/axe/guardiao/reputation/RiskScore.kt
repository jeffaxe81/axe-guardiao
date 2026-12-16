package com.axe.guardiao.reputation
import com.axe.guardiao.domain.Risk
fun classifyScore(score: Int?): Risk = when(score) {
    null -> Risk.UNKNOWN
    in 0..19 -> Risk.LOW
    in 20..59 -> Risk.MODERATE
    in 60..79 -> Risk.HIGH
    in 80..100 -> Risk.CRITICAL
    else -> Risk.UNKNOWN
}
