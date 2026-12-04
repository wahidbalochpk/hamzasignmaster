package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteRequestDao {
    @Query("SELECT * FROM quote_requests ORDER BY createdAt DESC")
    fun getAllRequests(): Flow<List<QuoteRequestEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRequest(request: QuoteRequestEntity): Long

    @Query("UPDATE quote_requests SET sentViaWhatsApp = 1 WHERE id = :id")
    suspend fun markSentViaWhatsApp(id: Int)

    @Query("DELETE FROM quote_requests WHERE id = :id")
    suspend fun deleteRequestById(id: Int)
}
