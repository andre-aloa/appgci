package com.corregedoria.processos.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "processos")
data class ProcessEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val numero: String,
    val interessado: String,
    val tipo: String, // PAD ou Sindicância
    val status: String,
    val dataAutuacao: Long,
    val prazoFinal: Long
)