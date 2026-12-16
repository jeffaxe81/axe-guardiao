package com.axe.guardiao.message
fun qrGuidance(kind:QrKind)=when(kind){
 QrKind.PIX_STRUCTURE->"Estrutura PIX reconhecida. Não confirma identidade ou segurança do destinatário."
 QrKind.URL->"Link detectado. Não será aberto automaticamente."
 QrKind.OTHER->"Conteúdo desconhecido."
 QrKind.INVALID->"Conteúdo inválido."
}