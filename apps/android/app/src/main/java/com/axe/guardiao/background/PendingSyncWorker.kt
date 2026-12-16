package com.axe.guardiao.background
import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
class PendingSyncWorker(context: Context, params: WorkerParameters): CoroutineWorker(context,params) {
    // No authorized remote transport yet. Never mark events delivered.
    override suspend fun doWork(): Result = Result.failure(androidx.work.workDataOf("reason" to "remote_transport_unavailable"))
}
