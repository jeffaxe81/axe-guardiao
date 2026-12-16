package com.axe.guardiao.camera
import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
fun cameraAllowed(context:Context)=context.checkSelfPermission(Manifest.permission.CAMERA)==PackageManager.PERMISSION_GRANTED