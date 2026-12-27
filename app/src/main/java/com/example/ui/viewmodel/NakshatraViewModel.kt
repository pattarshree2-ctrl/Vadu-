package com.example.ui.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.ProfileEntity
import com.example.data.model.AppLanguage
import com.example.data.model.AppTab
import com.example.data.model.GenderFilter
import com.example.data.model.MarriageType
import com.example.data.model.NakshatraStrings
import com.example.data.repository.ProfileRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RegistrationFormState(
    val name: String = "",
    val age: String = "",
    val gender: String = "female",
    val marriageType: Int = MarriageType.FIRST,
    val community: String = "Lingayat",
    val district: String = "Bengaluru",
    val height: String = "",
    val education: String = "",
    val job: String = "",
    val phone: String = "",
    val familyDetails: String = "",
    val photoPath: String = "",
    val nameError: Boolean = false,
    val ageError: Boolean = false,
    val heightError: Boolean = false,
    val educationError: Boolean = false,
    val jobError: Boolean = false,
    val phoneError: Boolean = false,
    val isSubmitting: Boolean = false
)

data class NakshatraUiState(
    val language: AppLanguage = AppLanguage.KANNADA,
    val showWelcome: Boolean = true,
    val activeTab: AppTab = AppTab.HOME,
    val selectedProfileId: String? = null,
    val marriageTypeFilter: Int = MarriageType.FIRST,
    val genderFilter: GenderFilter = GenderFilter.ALL,
    val districtFilter: String = "all",
    val communityFilter: String = "all",
    val ageMin: Float = 21f,
    val ageMax: Float = 80f,
    val keywordFilter: String = "",
    val allProfiles: List<ProfileEntity> = emptyList(),
    val form: RegistrationFormState = RegistrationFormState()
) {
    val selectedProfile: ProfileEntity?
        get() = selectedProfileId?.let { id -> allProfiles.firstOrNull { it.id == id } }

    val filteredProfiles: List<ProfileEntity>
        get() {
            val kw = keywordFilter.trim().lowercase()
            return allProfiles.filter { p ->
                p.marriageType == marriageTypeFilter &&
                    (genderFilter == GenderFilter.ALL || p.gender == genderFilter.key) &&
                    (districtFilter == "all" || p.district == districtFilter) &&
                    (communityFilter == "all" || p.community == communityFilter) &&
                    p.age in ageMin.toInt()..ageMax.toInt() &&
                    (kw.isEmpty() ||
                        p.education.lowercase().contains(kw) ||
                        p.job.lowercase().contains(kw) ||
                        p.name.lowercase().contains(kw) ||
                        p.nameEn.lowercase().contains(kw))
            }
        }

    val savedProfiles: List<ProfileEntity>
        get() = allProfiles.filter { it.isFavorite }

    val userAddedCount: Int
        get() = allProfiles.count { !it.isDemo }

    val hasActiveSearchFilters: Boolean
        get() = districtFilter != "all" ||
            communityFilter != "all" ||
            genderFilter != GenderFilter.ALL ||
            ageMin.toInt() > 21 ||
            ageMax.toInt() < 80 ||
            keywordFilter.isNotBlank()
}

private data class LocalNavFilterState(
    val showWelcome: Boolean = true,
    val activeTab: AppTab = AppTab.HOME,
    val selectedProfileId: String? = null,
    val marriageTypeFilter: Int = MarriageType.FIRST,
    val genderFilter: GenderFilter = GenderFilter.ALL,
    val districtFilter: String = "all",
    val communityFilter: String = "all",
    val ageMin: Float = 21f,
    val ageMax: Float = 80f,
    val keywordFilter: String = "",
    val form: RegistrationFormState = RegistrationFormState()
)

class NakshatraViewModel(
    private val repository: ProfileRepository
) : ViewModel() {

    private val localState = MutableStateFlow(LocalNavFilterState())

    private val _snackbarMessage = MutableSharedFlow<String>()
    val snackbarMessage: SharedFlow<String> = _snackbarMessage.asSharedFlow()

    val uiState: StateFlow<NakshatraUiState> = combine(
        repository.selectedLanguage,
        repository.profiles,
        localState
    ) { language, profiles, local ->
        NakshatraUiState(
            language = language,
            showWelcome = local.showWelcome,
            activeTab = local.activeTab,
            selectedProfileId = local.selectedProfileId,
            marriageTypeFilter = local.marriageTypeFilter,
            genderFilter = local.genderFilter,
            districtFilter = local.districtFilter,
            communityFilter = local.communityFilter,
            ageMin = local.ageMin,
            ageMax = local.ageMax,
            keywordFilter = local.keywordFilter,
            allProfiles = profiles,
            form = local.form
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = NakshatraUiState()
    )

    init {
        viewModelScope.launch {
            repository.seedDemoProfilesIfNeeded()
        }
    }

    fun selectLanguage(language: AppLanguage) {
        viewModelScope.launch {
            repository.setLanguage(language)
        }
    }

    fun enterApp() {
        localState.update { it.copy(showWelcome = false, activeTab = AppTab.HOME) }
    }

    fun openWelcomeScreen() {
        localState.update { it.copy(showWelcome = true, selectedProfileId = null) }
    }

    fun selectTab(tab: AppTab) {
        localState.update { it.copy(activeTab = tab, selectedProfileId = null) }
    }

    fun openProfile(profileId: String) {
        localState.update { it.copy(selectedProfileId = profileId) }
    }

    fun closeProfileDetail() {
        localState.update { it.copy(selectedProfileId = null) }
    }

    fun setMarriageTypeFilter(type: Int) {
        localState.update { it.copy(marriageTypeFilter = type) }
    }

    fun setGenderFilter(filter: GenderFilter) {
        localState.update { it.copy(genderFilter = filter) }
    }

    fun setDistrictFilter(district: String) {
        localState.update { it.copy(districtFilter = district) }
    }

    fun setCommunityFilter(community: String) {
        localState.update { it.copy(communityFilter = community) }
    }

    fun setAgeRange(minAge: Float, maxAge: Float) {
        localState.update { it.copy(ageMin = minAge, ageMax = maxAge) }
    }

    fun setKeywordFilter(keyword: String) {
        localState.update { it.copy(keywordFilter = keyword) }
    }

    fun resetFilters() {
        localState.update {
            it.copy(
                genderFilter = GenderFilter.ALL,
                districtFilter = "all",
                communityFilter = "all",
                ageMin = 21f,
                ageMax = 80f,
                keywordFilter = ""
            )
        }
    }

    fun applySearchFilters() {
        localState.update { it.copy(activeTab = AppTab.HOME, selectedProfileId = null) }
    }

    fun toggleFavorite(profile: ProfileEntity) {
        viewModelScope.launch {
            repository.toggleFavorite(profile.id, profile.isFavorite)
        }
    }

    fun deleteProfile(profile: ProfileEntity) {
        viewModelScope.launch {
            repository.deleteProfile(profile)
            localState.update { it.copy(selectedProfileId = null) }
            _snackbarMessage.emit(NakshatraStrings.profileDeletedSuccess(uiState.value.language))
        }
    }

    // Registration Form Updates
    fun updateForm(transform: (RegistrationFormState) -> RegistrationFormState) {
        localState.update { it.copy(form = transform(it.form)) }
    }

    fun onPhotoPicked(uri: Uri) {
        viewModelScope.launch {
            runCatching {
                repository.savePickedPhotoPermanently(uri)
            }.onSuccess { savedPath ->
                localState.update { it.copy(form = it.form.copy(photoPath = savedPath)) }
            }
        }
    }

    fun submitNewProfile() {
        val currentForm = localState.value.form
        val nameTrim = currentForm.name.trim()
        val ageInt = currentForm.age.trim().toIntOrNull()
        val heightTrim = currentForm.height.trim()
        val eduTrim = currentForm.education.trim()
        val jobTrim = currentForm.job.trim()
        val phoneTrim = currentForm.phone.trim()

        val nameErr = nameTrim.isEmpty()
        val ageErr = ageInt == null || ageInt !in 21..80
        val heightErr = heightTrim.isEmpty()
        val eduErr = eduTrim.isEmpty()
        val jobErr = jobTrim.isEmpty()
        val phoneErr = !Regex("^[6-9][0-9]{9}$").matches(phoneTrim)

        if (nameErr || ageErr || heightErr || eduErr || jobErr || phoneErr) {
            localState.update {
                it.copy(
                    form = currentForm.copy(
                        nameError = nameErr,
                        ageError = ageErr,
                        heightError = heightErr,
                        educationError = eduErr,
                        jobError = jobErr,
                        phoneError = phoneErr
                    )
                )
            }
            return
        }

        val entity = ProfileEntity(
            id = "user_${System.currentTimeMillis()}",
            name = nameTrim,
            nameEn = nameTrim,
            age = ageInt!!,
            gender = currentForm.gender,
            district = currentForm.district,
            community = currentForm.community,
            marriageType = currentForm.marriageType,
            education = eduTrim,
            job = jobTrim,
            height = heightTrim,
            photoPath = currentForm.photoPath,
            phone = phoneTrim,
            familyDetails = currentForm.familyDetails.trim(),
            isDemo = false,
            isFavorite = false,
            createdAt = System.currentTimeMillis()
        )

        localState.update { it.copy(form = it.form.copy(isSubmitting = true)) }

        viewModelScope.launch {
            repository.addProfile(entity)
            localState.update {
                it.copy(
                    marriageTypeFilter = entity.marriageType,
                    genderFilter = GenderFilter.ALL,
                    districtFilter = "all",
                    communityFilter = "all",
                    ageMin = 21f,
                    ageMax = 80f,
                    keywordFilter = "",
                    activeTab = AppTab.HOME,
                    form = RegistrationFormState()
                )
            }
            _snackbarMessage.emit(NakshatraStrings.profileAddedSuccess(uiState.value.language))
        }
    }

    class Factory(private val repository: ProfileRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return NakshatraViewModel(repository) as T
        }
    }
}
