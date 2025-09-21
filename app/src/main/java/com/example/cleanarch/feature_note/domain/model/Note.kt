package com.example.cleanarch.feature_note.domain.model

import android.os.Message
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.cleanarch.ui.theme.Pink40

@Entity
data class Note(
    val title: String,
    val content: String,
    val timestamp: Long,
    val color: Int,
    @PrimaryKey val id: Int? = null
) {
    companion object {
        val noteColors = listOf(Pink40)
    }
}

class InvalidNoteException(message: String): Exception(message)
