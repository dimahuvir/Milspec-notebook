package com.devnotebook.milspec.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devnotebook.milspec.data.AppDatabaseProvider
import com.devnotebook.milspec.data.Note
import com.devnotebook.milspec.data.NoteStatus
import com.devnotebook.milspec.data.NoteType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

class NoteViewModel : ViewModel() {
    private val dao = AppDatabaseProvider.noteDao()

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query

    val notes: StateFlow<List<Note>> = _query
        .flatMapLatest { q ->
            if (q.isBlank()) dao.observeAll() else dao.search(q)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setQuery(q: String) { _query.value = q }

    fun createQuick(title: String, body: String, type: NoteType, priority: Int) {
        if (title.isBlank() && body.isBlank()) return
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val serial = "SN-" + UUID.randomUUID().toString().take(8).uppercase()
            dao.upsert(
                Note(
                    id = UUID.randomUUID().toString(),
                    type = type,
                    priority = priority,
                    status = NoteStatus.OPEN,
                    title = title.ifBlank { body.take(32) },
                    body = body,
                    tags = "",
                    serial = serial,
                    createdAt = now,
                    updatedAt = now
                )
            )
        }
    }

    fun updateStatus(note: Note, status: NoteStatus) {
        viewModelScope.launch {
            dao.update(note.copy(status = status, updatedAt = System.currentTimeMillis()))
        }
    }

    fun delete(note: Note) {
        viewModelScope.launch { dao.delete(note) }
    }
}
