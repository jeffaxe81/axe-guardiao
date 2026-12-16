package com.axe.guardiao.background
import android.content.Context
import androidx.work.*
class SyncScheduler(private val context: Context) {
    fun enqueue(authorized:Boolean,transportConfigured:Boolean):Boolean {
        if(!authorized || !transportConfigured){cancel();return false}
        // Remote consumer is not configured in this release; do not enqueue misleading work.
        return false
    }
    fun cancel(){WorkManager.getInstance(context.applicationContext).cancelUniqueWork("guardiao-sync")}
    private fun reservedRequest():OneTimeWorkRequest {
        return OneTimeWorkRequestBuilder<PendingSyncWorker>().setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build()
    }
}
