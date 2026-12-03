package com.devnotebook.milspec.data

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromType(v: NoteType): String = v.name
    @TypeConverter
    fun toType(v: String): NoteType = NoteType.valueOf(v)

    @TypeConverter
    fun fromStatus(v: NoteStatus): String = v.name
    @TypeConverter
    fun toStatus(v: String): NoteStatus = NoteStatus.valueOf(v)
}
