package com.axe.guardiao.message
import java.text.Normalizer
import java.util.Locale
fun normalizedText(text: String): String = Normalizer.normalize(text.take(16384),Normalizer.Form.NFKD).replace(Regex("\\p{M}+"),"").replace(Regex("\\p{Cf}+"),"").lowercase(Locale.ROOT)
fun textSignals(text: String): Set<String> {
 val t=normalizedText(text)
 return buildSet {
 if (listOf("urgente","imediatamente","agora mesmo").any(t::contains)) add("urgencia")
 if (listOf("codigo de verificacao","senha","token").any(t::contains)) add("credenciais")
 if (listOf("pix","transferencia","boleto").any(t::contains)) add("pagamento")
 if (listOf("novo numero","troquei de numero").any(t::contains)) add("identidade")
 }
}