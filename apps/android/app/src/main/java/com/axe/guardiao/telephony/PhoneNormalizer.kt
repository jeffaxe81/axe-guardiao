package com.axe.guardiao.telephony
import com.google.i18n.phonenumbers.PhoneNumberUtil
class PhoneNormalizer {
    private val util = PhoneNumberUtil.getInstance()
    fun normalize(raw: String, region: String = "BR"): String? {
        if (raw.length !in 1..64 || raw.any { it !in '0'..'9' && it !in "+-(). " }) return null
        return try { val n = util.parse(raw,region); if (!n.hasExtension() && util.isValidNumber(n)) util.format(n,PhoneNumberUtil.PhoneNumberFormat.E164) else null } catch (_: com.google.i18n.phonenumbers.NumberParseException) { null }
    }
}
