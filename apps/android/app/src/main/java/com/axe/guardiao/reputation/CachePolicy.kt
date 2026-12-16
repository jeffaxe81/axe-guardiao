package com.axe.guardiao.reputation
fun validCacheWindow(now:Long,expires:Long,maxAge:Long):Boolean = now>=0 && maxAge>0 && expires>now && expires-now<=maxAge
