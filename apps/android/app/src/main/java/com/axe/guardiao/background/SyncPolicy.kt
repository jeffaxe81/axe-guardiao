package com.axe.guardiao.background
fun mayAttemptSync(networkAvailable: Boolean, authorized: Boolean, transportConfigured: Boolean): Boolean = networkAvailable && authorized && transportConfigured
