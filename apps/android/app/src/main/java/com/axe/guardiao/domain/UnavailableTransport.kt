package com.axe.guardiao.domain
class UnavailableTransport : FamilyTransport {
    override suspend fun dispatch(eventId: String): DeliveryState = DeliveryState.PENDING
}
