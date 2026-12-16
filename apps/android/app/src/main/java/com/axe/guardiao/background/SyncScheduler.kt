package com.axe.guardiao.background
import android.content.Context
import androidx.work.WorkManager
class SyncScheduler(private val context: Context) {
    // No authenticated transport exists yet; cancel stale work rather than report scheduling success.
    fun enqueue(authorized:Boolean,transportConfigured:Boolean):Boolean {
        cancel()
        return false
    }
    fun cancel(){WorkManager.getInstance(context.applicationContext).cancelUniqueWork("guardiao-sync")}
}
