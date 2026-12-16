package com.axe.guardiao.background
import android.content.Context
import androidx.work.*
class SyncScheduler(private val context: Context) {
    fun enqueue(authorized:Boolean,transportConfigured:Boolean):Boolean {
        if(!authorized || !transportConfigured)return false
        val request = OneTimeWorkRequestBuilder<PendingSyncWorker>().setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build()
        WorkManager.getInstance(context).enqueueUniqueWork("guardiao-sync", ExistingWorkPolicy.KEEP, request)
        return true
    }
}
