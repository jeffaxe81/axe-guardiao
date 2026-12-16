package com.axe.guardiao.telephony
import android.content.Context
import android.content.Intent
import android.net.Uri
fun dialFamily(context: Context, e164: String): Boolean {
    if (!Regex("^\\+[1-9][0-9]{6,14}$").matches(e164)) return false
    return openDialer(context,e164)
}
fun dialEmergency(context:Context,number:String):Boolean {
    if(number !in setOf("190","192","193"))return false
    return openDialer(context,number)
}
private fun openDialer(context:Context,number:String):Boolean {
    return try { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.fromParts("tel",number,null)).apply { if(context !is android.app.Activity)addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }); true } catch (_: android.content.ActivityNotFoundException) { false } catch (_: SecurityException) { false } catch (_: IllegalArgumentException) { false }
}
