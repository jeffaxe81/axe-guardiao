package com.axe.guardiao.reputation
import android.os.SystemClock
class SnapshotClock(private val wallAtInstall:Long,private val elapsedAtInstall:Long=SystemClock.elapsedRealtime()){
 init{require(wallAtInstall>0 && elapsedAtInstall>=0)}
 fun now():Long {val delta=(SystemClock.elapsedRealtime()-elapsedAtInstall).coerceAtLeast(0);return maxOf(System.currentTimeMillis(),if(wallAtInstall>Long.MAX_VALUE-delta)Long.MAX_VALUE else wallAtInstall+delta)}
}