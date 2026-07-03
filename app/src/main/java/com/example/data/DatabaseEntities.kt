package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity for saving favorited articles/materi by their unique string ID.
 */
@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val id: String,
    val timestamp: Long = System.currentTimeMillis()
)

/**
 * Entity for recording Dzikir (dhikr) session histories.
 */
@Entity(tableName = "dhikr_sessions")
data class DhikrSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val dhikrId: String,       // e.g. "nafas", "alif", "ismu_dzat", "bismillah"
    val count: Int,            // Number of repetitions counted
    val target: Int,           // Target set (e.g. 33, 99, 500, 786)
    val timestamp: Long = System.currentTimeMillis()
)
