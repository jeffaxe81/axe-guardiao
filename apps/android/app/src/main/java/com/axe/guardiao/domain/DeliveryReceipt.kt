package com.axe.guardiao.domain
data class DeliveryReceipt(val eventId: String, val state: DeliveryState)
fun DeliveryReceipt.humanAttended() = state == DeliveryState.ATTENDED
