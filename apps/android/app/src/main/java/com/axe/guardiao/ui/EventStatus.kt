package com.axe.guardiao.ui
import com.axe.guardiao.domain.DeliveryState
fun deliveryLabel(state: DeliveryState): String = when(state) {
    DeliveryState.PENDING -> "Aguardando envio"
    DeliveryState.PROVIDER_ACCEPTED -> "Aceito pelo serviço; recebimento não confirmado"
    DeliveryState.DEVICE_RECEIVED -> "Recebido pelo dispositivo"
    DeliveryState.ACKNOWLEDGED -> "Recebimento confirmado"
    DeliveryState.ATTENDED -> "Atendimento confirmado"
    DeliveryState.EXPIRED -> "Alerta expirado"
}
