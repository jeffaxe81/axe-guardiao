package com.axe.guardiao.security
import android.app.Activity
import android.view.WindowManager
fun protectScreen(activity:Activity){activity.window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)}