package com.axe.guardiao.reputation
import android.os.SystemClock
class SnapshotClock(private val wallAtInstall:Long,private val elapsedAtInstall:Long=SystemClock.elapsedRealtime()){
 fun now():Long {val delta=(SystemClock.elapsedRealtime()-elapsedAtInstall).coerceAtLeast(0);return maxOf(System.currentTimeMillis(),Math.addExact(wallAtInstall,delta))}
}