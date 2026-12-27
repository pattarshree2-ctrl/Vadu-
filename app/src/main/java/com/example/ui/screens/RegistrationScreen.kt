package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddAPhoto
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.FamilyRestroom
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Height
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PersonAdd
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.NakshatraStrings
import com.example.ui.components.GoldFiligreeTitle
import com.example.ui.components.GradientActionButton
import com.example.ui.components.NakshatraTopBar
import com.example.ui.theme.CyanButtonEnd
import com.example.ui.theme.CyanGlow
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.NavyDeep
import com.example.ui.theme.NavyFieldBg
import com.example.ui.theme.NavyFieldBorder
import com.example.ui.theme.NavyHeader
import com.example.ui.theme.NavySurface
import com.example.ui.theme.SurfaceWhite
import com.example.ui.viewmodel.RegistrationFormState
import java.io.File

@Composable
fun RegistrationScreen(
    language: AppLanguage,
    form: RegistrationFormState,
    onUpdateForm: ((RegistrationFormState) -> RegistrationFormState) -> Unit,
    onPhotoPicked: (Uri) -> Unit,
    onSubmit: () -> Unit
) {
    // Zero-permission Android Photo Picker (Google Play compliant)
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            onPhotoPicked(uri)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(NavyDeep, NavySurface, NavyHeader))
            )
    ) {
        NakshatraTopBar(
            title = NakshatraStrings.appName(language),
            startColor = NavyHeader,
            endColor = NavyDeep
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                GoldFiligreeTitle(
                    title = NakshatraStrings.titleAdd(language),
                    icon = Icons.Rounded.PersonAdd,
                    textColor = GoldBright,
                    accentColor = GoldPrimary
                )

                // Dashed Photo Upload Box matching Screen 6 mockup
                Box(
                    modifier = Modifier
                        .size(width = 186.dp, height = 144.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .background(NavyFieldBg.copy(alpha = 0.8f))
                        .clickable {
                            photoPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        }
                        .testTag("registration_photo_picker"),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawRoundRect(
                            color = if (form.photoPath.isNotBlank()) CyanGlow else GoldBright.copy(alpha = 0.85f),
                            cornerRadius = CornerRadius(22.dp.toPx(), 22.dp.toPx()),
                            style = Stroke(
                                width = 2.dp.toPx(),
                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f), 0f)
                            )
                        )
                    }

                    val pickedFile = form.photoPath.takeIf { it.isNotBlank() }?.let { File(it) }?.takeIf { it.exists() }
                    if (pickedFile != null) {
                        AsyncImage(
                            model = pickedFile,
                            contentDescription = stringResource(R.string.cd_profile_photo),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(4.dp)
                                .clip(RoundedCornerShape(18.dp))
                        )
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AddAPhoto,
                                contentDescription = stringResource(R.string.cd_upload_photo),
                                tint = CyanGlow,
                                modifier = Modifier.size(44.dp)
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = NakshatraStrings.uploadPhoto(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = SurfaceWhite
                            )
                        }
                    }
                }

                if (form.photoPath.isNotBlank()) {
                    Text(
                        text = NakshatraStrings.changePhoto(language),
                        style = MaterialTheme.typography.labelMedium,
                        color = CyanGlow,
                        modifier = Modifier.clickable {
                            photoPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        }
                    )
                }

                NavyOutlinedInput(
                    value = form.name,
                    onValueChange = { v -> onUpdateForm { it.copy(name = v, nameError = false) } },
                    label = NakshatraStrings.fullName(language),
                    icon = Icons.Rounded.Person,
                    isError = form.nameError,
                    errorText = NakshatraStrings.errRequired(language),
                    testTag = "reg_name_input"
                )

                NavyOutlinedInput(
                    value = form.age,
                    onValueChange = { v ->
                        if (v.length <= 2 && v.all { it.isDigit() }) {
                            onUpdateForm { it.copy(age = v, ageError = false) }
                        }
                    },
                    label = NakshatraStrings.age(language),
                    icon = Icons.Rounded.CalendarMonth,
                    keyboardType = KeyboardType.Number,
                    isError = form.ageError,
                    errorText = NakshatraStrings.errAge(language),
                    testTag = "reg_age_input"
                )

                LocalizedDropdownField(
                    label = NakshatraStrings.brideOrGroom(language),
                    selectedKey = form.gender,
                    items = linkedMapOf(
                        "female" to listOf("ವಧು", "Bride", "वधू", "वधू"),
                        "male" to listOf("ವರ", "Groom", "वर", "वर")
                    ),
                    language = language,
                    leadingIcon = Icons.Rounded.Person,
                    onSelect = { v -> onUpdateForm { it.copy(gender = v) } },
                    darkTheme = true,
                    testTag = "reg_gender_dropdown"
                )

                LocalizedDropdownField(
                    label = NakshatraStrings.marriageCategory(language),
                    selectedKey = form.marriageType.toString(),
                    items = linkedMapOf(
                        "0" to listOf("ಮೊದಲನೇ ಮದುವೆ", "First Marriage", "पहली शादी", "पहिले लग्न"),
                        "1" to listOf("ಎರಡನೇ ಮದುವೆ", "Remarriage", "पुनर्विवाह", "पुनर्विवाह")
                    ),
                    language = language,
                    leadingIcon = Icons.Rounded.VolunteerActivism,
                    onSelect = { v -> onUpdateForm { it.copy(marriageType = v.toIntOrNull() ?: 0) } },
                    darkTheme = true,
                    testTag = "reg_marriage_dropdown"
                )

                LocalizedDropdownField(
                    label = NakshatraStrings.community(language),
                    selectedKey = form.community,
                    items = NakshatraStrings.selectableCommunities(),
                    language = language,
                    leadingIcon = Icons.Rounded.Groups,
                    onSelect = { v -> onUpdateForm { it.copy(community = v) } },
                    darkTheme = true,
                    testTag = "reg_community_dropdown"
                )

                LocalizedDropdownField(
                    label = NakshatraStrings.district(language),
                    selectedKey = form.district,
                    items = NakshatraStrings.selectableDistricts(),
                    language = language,
                    leadingIcon = Icons.Rounded.LocationOn,
                    onSelect = { v -> onUpdateForm { it.copy(district = v) } },
                    darkTheme = true,
                    testTag = "reg_district_dropdown"
                )

                NavyOutlinedInput(
                    value = form.height,
                    onValueChange = { v -> onUpdateForm { it.copy(height = v, heightError = false) } },
                    label = NakshatraStrings.height(language),
                    icon = Icons.Rounded.Height,
                    isError = form.heightError,
                    errorText = NakshatraStrings.errRequired(language),
                    testTag = "reg_height_input"
                )

                NavyOutlinedInput(
                    value = form.education,
                    onValueChange = { v -> onUpdateForm { it.copy(education = v, educationError = false) } },
                    label = NakshatraStrings.education(language),
                    icon = Icons.Rounded.School,
                    isError = form.educationError,
                    errorText = NakshatraStrings.errRequired(language),
                    testTag = "reg_education_input"
                )

                NavyOutlinedInput(
                    value = form.job,
                    onValueChange = { v -> onUpdateForm { it.copy(job = v, jobError = false) } },
                    label = NakshatraStrings.occupation(language),
                    icon = Icons.Rounded.Work,
                    isError = form.jobError,
                    errorText = NakshatraStrings.errRequired(language),
                    testTag = "reg_job_input"
                )

                NavyOutlinedInput(
                    value = form.phone,
                    onValueChange = { v ->
                        if (v.length <= 10 && v.all { it.isDigit() }) {
                            onUpdateForm { it.copy(phone = v, phoneError = false) }
                        }
                    },
                    label = NakshatraStrings.whatsappNumber(language),
                    icon = Icons.Rounded.Phone,
                    keyboardType = KeyboardType.Phone,
                    isError = form.phoneError,
                    errorText = NakshatraStrings.errPhone(language),
                    testTag = "reg_phone_input"
                )

                NavyOutlinedInput(
                    value = form.familyDetails,
                    onValueChange = { v -> onUpdateForm { it.copy(familyDetails = v) } },
                    label = NakshatraStrings.familyOptional(language),
                    icon = Icons.Rounded.FamilyRestroom,
                    singleLine = false,
                    minLines = 3,
                    isError = false,
                    errorText = "",
                    testTag = "reg_family_input"
                )

                Spacer(Modifier.height(6.dp))

                GradientActionButton(
                    text = NakshatraStrings.submit(language),
                    icon = Icons.Rounded.CheckCircle,
                    startColor = CyanGlow,
                    endColor = CyanButtonEnd,
                    textColor = NavyDeep,
                    borderColor = SurfaceWhite.copy(alpha = 0.7f),
                    onClick = onSubmit,
                    testTag = "reg_submit_button"
                )

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun NavyOutlinedInput(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1,
    isError: Boolean = false,
    errorText: String = "",
    testTag: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isError) ErrorCoral else CyanGlow
            )
        },
        singleLine = singleLine,
        minLines = minLines,
        isError = isError,
        supportingText = if (isError && errorText.isNotBlank()) {
            { Text(errorText, color = ErrorCoral) }
        } else null,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = NavyFieldBg,
            unfocusedContainerColor = NavyFieldBg,
            errorContainerColor = NavyFieldBg,
            focusedBorderColor = CyanGlow,
            unfocusedBorderColor = NavyFieldBorder,
            errorBorderColor = ErrorCoral,
            focusedTextColor = SurfaceWhite,
            unfocusedTextColor = SurfaceWhite,
            errorTextColor = SurfaceWhite,
            focusedLabelColor = CyanGlow,
            unfocusedLabelColor = SurfaceWhite.copy(alpha = 0.78f),
            errorLabelColor = ErrorCoral,
            cursorColor = CyanGlow
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
    )
}
