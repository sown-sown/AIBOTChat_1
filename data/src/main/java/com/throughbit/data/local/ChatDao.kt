package com.throughbit.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertChat(chat: ChatEntity)

    @Query("SELECT * FROM chat_table ORDER BY timestamp ASC")
    fun getAllChats(): Flow<List<ChatEntity>>

    @Query("DELETE FROM chat_table")
    fun deleteAllChats()
}
