package com.axe.guardiao.telephony
import com.google.i18n.phonenumbers.PhoneNumberUtil
class PhoneNormalizer {
    private val util = PhoneNumberUtil.getInstance()
    fun normalize(raw: String, region: String = "BR"): String? {
        if (raw.length > 64 || raw.any { it.isLetter() }) return null
        return try { val n = util.parse(raw,region); if (util.isValidNumber(n)) util.format(n,PhoneNumberUtil.PhoneNumberFormat.E164) else null } catch (_: com.google.i18n.phonenumbers.NumberParseException) { null }
    }
}
