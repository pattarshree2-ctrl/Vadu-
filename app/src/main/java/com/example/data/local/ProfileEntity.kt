package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class ProfileEntity(
    @PrimaryKey val id: String,
    val name: String,
    val nameEn: String = "",
    val age: Int,
    val gender: String, // "female" or "male"
    val district: String,
    val community: String,
    val marriageType: Int, // 0 = first, 1 = remarriage
    val education: String,
    val job: String,
    val height: String,
    val photoPath: String, // "res:img_bride_kavya" or local file path
    val phone: String,
    val familyDetails: String,
    val isDemo: Boolean = false,
    val isFavorite: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
