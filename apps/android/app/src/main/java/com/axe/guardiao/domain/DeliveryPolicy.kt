package com.axe.guardiao.domain
fun requiresHumanFollowup(state: DeliveryState): Boolean = when (state) {
    DeliveryState.ATTENDED, DeliveryState.EXPIRED -> false
    else -> true
}
fun priority(kind: EventKind): Int = when(kind) {
    EventKind.HELP -> 0
    EventKind.FRAUD_WARNING -> 2
    EventKind.WELLBEING -> 3
}
