package com.axe.guardiao.storage
import androidx.room.*
@Dao
interface EventDao {
    @Insert(onConflict = OnConflictStrategy.ABORT) suspend fun insert(event: EventEntity)
    @Query("SELECT * FROM event_outbox ORDER BY createdAtMillis, id LIMIT 100") suspend fun pending(): List<EventEntity>
    @Query("SELECT * FROM event_outbox ORDER BY createdAtMillis, id LIMIT :limit") suspend fun firstPage(limit: Int): List<EventEntity>
    @Query("SELECT * FROM event_outbox WHERE createdAtMillis > :time OR (createdAtMillis = :time AND id > :id) ORDER BY createdAtMillis, id LIMIT :limit") suspend fun after(time: Long,id: String,limit: Int): List<EventEntity>
    @Query("SELECT COUNT(*) FROM event_outbox") suspend fun count(): Int
    @Query("DELETE FROM event_outbox") suspend fun clearAll(): Int
    @Query("DELETE FROM event_outbox WHERE id = :id") suspend fun remove(id: String)
}
