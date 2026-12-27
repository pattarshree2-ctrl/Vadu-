package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ProfileEntity::class], version = 1, exportSchema = false)
abstract class NakshatraDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao

    companion object {
        @Volatile
        private var INSTANCE: NakshatraDatabase? = null

        fun getInstance(context: Context): NakshatraDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    NakshatraDatabase::class.java,
                    "nakshatra_matrimony.db"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }

        val initialDemoProfiles = listOf(
            ProfileEntity(
                id = "demo1",
                name = "ಕಾವ್ಯ",
                nameEn = "Kavya",
                age = 27,
                gender = "female",
                district = "Mysuru",
                community = "Vishwakarma",
                marriageType = 0,
                education = "B.E. Computer Science",
                job = "Software Engineer",
                height = "5 ft 4 in",
                photoPath = "res:img_bride_kavya",
                phone = "",
                familyDetails = "Parents settled in Mysuru. Well-educated and traditional family.",
                isDemo = true,
                isFavorite = true,
                createdAt = 1004L
            ),
            ProfileEntity(
                id = "demo2",
                name = "ರಾಘವೇಂದ್ರ",
                nameEn = "Raghavendra",
                age = 29,
                gender = "male",
                district = "Bengaluru",
                community = "Lingayat",
                marriageType = 0,
                education = "MBA",
                job = "Manager",
                height = "5 ft 9 in",
                photoPath = "res:img_groom_raghavendra",
                phone = "",
                familyDetails = "Respectable family from Bengaluru with values blending tradition and modernity.",
                isDemo = true,
                isFavorite = false,
                createdAt = 1003L
            ),
            ProfileEntity(
                id = "demo3",
                name = "ಸಿಂಧು",
                nameEn = "Sindhu",
                age = 31,
                gender = "female",
                district = "Hassan",
                community = "Vokkaliga",
                marriageType = 1,
                education = "B.Ed",
                job = "Teacher",
                height = "5 ft 3 in",
                photoPath = "res:img_bride_sindhu",
                phone = "",
                familyDetails = "Warm and supportive joint family residing in Hassan.",
                isDemo = true,
                isFavorite = false,
                createdAt = 1002L
            ),
            ProfileEntity(
                id = "demo4",
                name = "ಮಹೇಶ್",
                nameEn = "Mahesh",
                age = 34,
                gender = "male",
                district = "Mandya",
                community = "Vishwakarma",
                marriageType = 1,
                education = "B.Com",
                job = "Business",
                height = "5 ft 8 in",
                photoPath = "res:img_groom_mahesh",
                phone = "",
                familyDetails = "Established family business in Mandya, caring and simple lifestyle.",
                isDemo = true,
                isFavorite = false,
                createdAt = 1001L
            )
        )
    }
}
