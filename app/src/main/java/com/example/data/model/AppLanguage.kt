package com.example.data.model

enum class AppLanguage(val code: String, val nativeLabel: String) {
    KANNADA("kn", "ಕನ್ನಡ"),
    ENGLISH("en", "English"),
    HINDI("hi", "हिंदी"),
    MARATHI("mr", "मराठी");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: KANNADA
    }
}

enum class AppTab(val index: Int) {
    HOME(0),
    SEARCH(1),
    ADD(2),
    SAVED(3),
    SETTINGS(4)
}

enum class GenderFilter(val key: String) {
    ALL("all"),
    FEMALE("female"),
    MALE("male")
}

object MarriageType {
    const val FIRST = 0
    const val REMARRIAGE = 1
}
