package com.axe.guardiao.ai
import com.axe.guardiao.domain.*
fun fuseAdvisory(rule:Assessment,model:Assessment):Assessment {
 val high=setOf(Risk.HIGH,Risk.CRITICAL)
 return when {rule.risk in high->Assessment(Risk.HIGH);model.risk in high->Assessment(Risk.HIGH);rule.risk==Risk.MODERATE || model.risk==Risk.MODERATE->Assessment(Risk.MODERATE);else->Assessment(Risk.UNKNOWN)}
}