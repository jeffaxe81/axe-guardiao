package com.axe.guardiao.telephony
import android.app.role.RoleManager
import android.content.Context
import android.content.Intent
import android.os.Build
fun screeningRoleRequest(context: Context): Intent? {
    if (Build.VERSION.SDK_INT < 29) return null
    val manager = context.getSystemService(RoleManager::class.java) ?: return null
    return if (manager.isRoleAvailable(RoleManager.ROLE_CALL_SCREENING) && !manager.isRoleHeld(RoleManager.ROLE_CALL_SCREENING)) manager.createRequestRoleIntent(RoleManager.ROLE_CALL_SCREENING) else null
}
