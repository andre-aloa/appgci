package com.corregedoria.processos.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ProcessDao {

    @Insert
    suspend fun insert(process: ProcessEntity)

    @Query("SELECT * FROM processos ORDER BY prazoFinal ASC")
    fun listAll(): Flow<List<ProcessEntity>>

    @Query("SELECT * FROM processos WHERE prazoFinal <= :limit AND status != 'ARQUIVADO'")
    suspend fun dueSoon(limit: Long): List<ProcessEntity>
}