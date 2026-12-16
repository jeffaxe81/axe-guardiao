package com.axe.guardiao.storage
import androidx.room.*
@Dao
interface EventDao {
    @Insert(onConflict = OnConflictStrategy.ABORT) suspend fun insert(event: EventEntity)
    @Query("SELECT * FROM event_outbox ORDER BY createdAtMillis, id") suspend fun pending(): List<EventEntity>
    @Query("DELETE FROM event_outbox WHERE id = :id") suspend fun remove(id: String)
}
