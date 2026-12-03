package com.devnotebook.milspec.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class NoteType { NOTE, BUG, TASK, IDEA }

enum class NoteStatus { OPEN, IN_PROGRESS, BLOCKED, DONE, CANCELLED }

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey val id: String,
    val type: NoteType,
    val priority: Int,          // 0..3 (0 = P0 критич.)
    val status: NoteStatus,
    val title: String,
    val body: String,
    val tags: String,           // CSV
    val serial: String,         // S/N
    val createdAt: Long,
    val updatedAt: Long
)
