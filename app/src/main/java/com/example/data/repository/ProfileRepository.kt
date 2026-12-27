package com.example.data.repository

import android.content.Context
import android.net.Uri
import com.example.data.local.NakshatraDatabase
import com.example.data.local.PreferencesManager
import com.example.data.local.ProfileDao
import com.example.data.local.ProfileEntity
import com.example.data.model.AppLanguage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

class ProfileRepository(
    private val appContext: Context,
    private val profileDao: ProfileDao,
    private val preferencesManager: PreferencesManager
) {
    val profiles: Flow<List<ProfileEntity>> = profileDao.observeAllProfiles()
    val selectedLanguage: Flow<AppLanguage> = preferencesManager.selectedLanguage

    suspend fun seedDemoProfilesIfNeeded() {
        withContext(Dispatchers.IO) {
            if (profileDao.getProfileCount() == 0) {
                profileDao.insertAll(NakshatraDatabase.initialDemoProfiles)
            }
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        preferencesManager.setLanguage(language)
    }

    suspend fun toggleFavorite(id: String, currentFavorite: Boolean) {
        profileDao.updateFavorite(id, !currentFavorite)
    }

    suspend fun addProfile(profile: ProfileEntity) {
        profileDao.insertProfile(profile)
    }

    suspend fun deleteProfile(profile: ProfileEntity) {
        withContext(Dispatchers.IO) {
            if (profile.photoPath.isNotBlank() && !profile.photoPath.startsWith("res:")) {
                runCatching { File(profile.photoPath).delete() }
            }
            profileDao.deleteProfileById(profile.id)
        }
    }

    /**
     * Copies a photo chosen via Android's zero-permission Photo Picker into app-private storage
     * so the profile portrait remains permanently available across app restarts.
     */
    suspend fun savePickedPhotoPermanently(uri: Uri): String = withContext(Dispatchers.IO) {
        val photosDir = File(appContext.filesDir, "profile_photos").apply {
            if (!exists()) mkdirs()
        }
        val targetFile = File(photosDir, "profile_${UUID.randomUUID()}.jpg")
        appContext.contentResolver.openInputStream(uri)?.use { input ->
            FileOutputStream(targetFile).use { output ->
                input.copyTo(output)
            }
        } ?: error("Unable to read selected image")
        targetFile.absolutePath
    }
}
