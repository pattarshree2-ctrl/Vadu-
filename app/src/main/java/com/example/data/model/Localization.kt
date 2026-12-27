package com.example.data.model

object NakshatraStrings {
    private fun pick(lang: AppLanguage, kn: String, en: String, hi: String, mr: String): String =
        when (lang) {
            AppLanguage.KANNADA -> kn
            AppLanguage.ENGLISH -> en
            AppLanguage.HINDI -> hi
            AppLanguage.MARATHI -> mr
        }

    fun appName(lang: AppLanguage) = pick(lang, "ನಕ್ಷತ್ರ", "Nakshatra", "नक्षत्र", "नक्षत्र")
    fun tagline(lang: AppLanguage) = pick(lang, "ವಧು-ವರ ವೇದಿಕೆ", "Bride & Groom Platform", "वधू-वर मंच", "वधू-वर मंच")
    fun freeBadgeTop(lang: AppLanguage) = "100%"
    fun freeBadgeBottom(lang: AppLanguage) = pick(lang, "ಉಚಿತ", "Free", "मुफ़्त", "मोफत")
    fun continueLabel(lang: AppLanguage) = pick(lang, "ಮುಂದುವರಿಸಿ", "Continue", "आगे बढ़ें", "पुढे जा")

    // Nav labels
    fun navHome(lang: AppLanguage) = pick(lang, "ಮುಖಪುಟ", "Home", "होम", "मुख्यपृष्ठ")
    fun navSearch(lang: AppLanguage) = pick(lang, "ಹುಡುಕಿ", "Search", "खोजें", "शोधा")
    fun navAdd(lang: AppLanguage) = pick(lang, "ಸೇರಿಸಿ", "Add", "जोड़ें", "जोडा")
    fun navSaved(lang: AppLanguage) = pick(lang, "ಉಳಿಸಿದವು", "Saved", "पसंदीदा", "आवडते")
    fun navSettings(lang: AppLanguage) = pick(lang, "ಪ್ರೊಫೈಲ್", "Profile", "प्रोफ़ाइल", "प्रोफाइल")

    // Screen titles
    fun titleSearch(lang: AppLanguage) = pick(lang, "ಹುಡುಕಿ", "Search Matches", "खोजें", "शोधा")
    fun titleAdd(lang: AppLanguage) = pick(lang, "ಪ್ರೊಫೈಲ್ ಸೇರಿಸಿ", "Add Profile", "प्रोफ़ाइल जोड़ें", "प्रोफाइल जोडा")
    fun titleSaved(lang: AppLanguage) = pick(lang, "ಉಳಿಸಿದವು", "Saved Profiles", "पसंदीदा", "आवडते")
    fun titleSettings(lang: AppLanguage) = pick(lang, "ಸೆಟ್ಟಿಂಗ್ಸ್", "Settings", "सेटिंग्स", "सेटिंग्ज")

    // Categories & filters
    fun firstMarriage(lang: AppLanguage) = pick(lang, "ಮೊದಲನೇ ಮದುವೆ", "First Marriage", "पहली शादी", "पहिले लग्न")
    fun secondMarriage(lang: AppLanguage) = pick(lang, "ಎರಡನೇ ಮದುವೆ", "Remarriage", "पुनर्विवाह", "पुनर्विवाह")
    fun all(lang: AppLanguage) = pick(lang, "ಎಲ್ಲಾ", "All", "सभी", "सर्व")
    fun bride(lang: AppLanguage) = pick(lang, "ವಧು", "Bride", "वधू", "वधू")
    fun groom(lang: AppLanguage) = pick(lang, "ವರ", "Groom", "वर", "वर")
    fun profilesCountSuffix(lang: AppLanguage) = pick(lang, "ಪ್ರೊಫೈಲ್‌ಗಳು", "Profiles", "प्रोफ़ाइल", "प्रोफाइल")
    fun years(lang: AppLanguage) = pick(lang, "ವರ್ಷ", "yrs", "वर्ष", "वर्षे")
    fun sampleBadge(lang: AppLanguage) = pick(lang, "ಮಾದರಿ", "Sample", "नमूना", "नमुना")
    fun community(lang: AppLanguage) = pick(lang, "ಸಮುದಾಯ", "Community", "समुदाय", "समाज")
    fun district(lang: AppLanguage) = pick(lang, "ಜಿಲ್ಲೆ", "District", "जिला", "जिल्हा")
    fun age(lang: AppLanguage) = pick(lang, "ವಯಸ್ಸು", "Age", "उम्र", "वय")
    fun moreDetails(lang: AppLanguage) = pick(lang, "ಹೆಚ್ಚುವರಿ ವಿವರಗಳು", "More Details", "अतिरिक्त विवरण", "अधिक तपशील")
    fun keywordHint(lang: AppLanguage) = pick(lang, "ಶಿಕ್ಷಣ ಅಥವಾ ಉದ್ಯೋಗ ಹುಡುಕಿ", "Education or job keyword", "शिक्षा या पेशा खोजें", "शिक्षण किंवा व्यवसाय शोधा")
    fun searchButton(lang: AppLanguage) = pick(lang, "ಹುಡುಕಿ", "Search", "खोजें", "शोधा")
    fun resetFilters(lang: AppLanguage) = pick(lang, "ಮರುಹೊಂದಿಸಿ", "Reset Filters", "रीसेट करें", "रीसेट करा")
    fun activeFiltersNotice(lang: AppLanguage) = pick(lang, "ಫಿಲ್ಟರ್ ಸಕ್ರಿಯ", "Filtered", "फ़िल्टर सक्रिय", "फिल्टर सक्रिय")

    // Empty states
    fun noProfilesFound(lang: AppLanguage) = pick(lang, "ಪ್ರೊಫೈಲ್‌ಗಳು ಸಿಗಲಿಲ್ಲ", "No profiles found", "कोई प्रोफ़ाइल नहीं मिली", "प्रोफाइल सापडले नाही")
    fun noProfilesTip(lang: AppLanguage) = pick(
        lang,
        "ಬೇರೆ ಫಿಲ್ಟರ್ ಆಯ್ಕೆ ಮಾಡಿ ಅಥವಾ ಹೊಸ ಪ್ರೊಫೈಲ್ ಸೇರಿಸಿ.",
        "Try adjusting your filters or add a new profile.",
        "अन्य फ़िल्टर चुनें या नया प्रोफ़ाइल जोड़ें।",
        "इतर फिल्टर निवडा किंवा नवीन प्रोफाइल जोडा."
    )
    fun noSavedProfiles(lang: AppLanguage) = pick(lang, "ಉಳಿಸಿದ ಪ್ರೊಫೈಲ್‌ಗಳು ಇಲ್ಲ", "No saved profiles yet", "अभी कोई पसंदीदा प्रोफ़ाइल नहीं", "अजून आवडते प्रोफाइल नाहीत")
    fun noSavedTip(lang: AppLanguage) = pick(
        lang,
        "ಇಷ್ಟವಾದ ಪ್ರೊಫೈಲ್‌ಗಳನ್ನು ಉಳಿಸಲು ಹೃದಯದ ಐಕಾನ್ ಒತ್ತಿ.",
        "Tap the heart icon on any profile to shortlist it here.",
        "पसंदीदा प्रोफ़ाइल को सहेजने के लिए दिल आइकन दबाएं।",
        "आवडते प्रोफाइल जतन करण्यासाठी हृदय चिन्हावर टॅप करा."
    )
    fun browseMatches(lang: AppLanguage) = pick(lang, "ಪ್ರೊಫೈಲ್‌ಗಳನ್ನು ನೋಡಿ", "Browse Profiles", "प्रोफ़ाइल देखें", "प्रोफाइल पहा")

    // Biodata detail
    fun height(lang: AppLanguage) = pick(lang, "ಎತ್ತರ", "Height", "कद", "उंची")
    fun education(lang: AppLanguage) = pick(lang, "ಶಿಕ್ಷಣ", "Education", "शिक्षा", "शिक्षण")
    fun occupation(lang: AppLanguage) = pick(lang, "ಉದ್ಯೋಗ", "Occupation", "पेशा", "व्यवसाय")
    fun familyDetails(lang: AppLanguage) = pick(lang, "ಕುಟುಂಬದ ವಿವರ", "Family Details", "परिवार का विवरण", "कुटुंबाचा तपशील")
    fun marriageCategory(lang: AppLanguage) = pick(lang, "ಮದುವೆ ವಿಭಾಗ", "Marriage Category", "विवाह प्रकार", "विवाह प्रकार")
    fun whatsappContact(lang: AppLanguage) = pick(lang, "WhatsApp ಸಂಪರ್ಕಿಸಿ", "Contact on WhatsApp", "WhatsApp संपर्क करें", "WhatsApp संपर्क करा")
    fun sampleProfileNote(lang: AppLanguage) = pick(
        lang,
        "ಇದು ಮಾದರಿ ಪ್ರೊಫೈಲ್ ಆಗಿದೆ. ನೈಜ ಸಂಪರ್ಕಕ್ಕೆ ಹೊಸ ಪ್ರೊಫೈಲ್ ಸೇರಿಸಿ.",
        "This is a sample profile. Add a real profile to enable WhatsApp contact.",
        "यह एक नमूना प्रोफ़ाइल है। WhatsApp संपर्क के लिए नया प्रोफ़ाइल जोड़ें।",
        "हे नमुना प्रोफाइल आहे. WhatsApp संपर्कासाठी नवीन प्रोफाइल जोडा."
    )
    fun deleteProfile(lang: AppLanguage) = pick(lang, "ಪ್ರೊಫೈಲ್ ಅಳಿಸಿ", "Delete Profile", "प्रोफ़ाइल हटाएं", "प्रोफाइल हटवा")
    fun deleteConfirmTitle(lang: AppLanguage) = pick(lang, "ಪ್ರೊಫೈಲ್ ಅಳಿಸಬೇಕೇ?", "Delete this profile?", "क्या यह प्रोफ़ाइल हटाएं?", "हे प्रोफाइल हटवायचे का?")
    fun deleteConfirmBody(lang: AppLanguage) = pick(
        lang,
        "ಈ ಪ್ರೊಫೈಲ್ ನಿಮ್ಮ ಮೊಬೈಲ್‌ನಿಂದ ಶಾಶ್ವತವಾಗಿ ಅಳಿಸಲ್ಪಡುತ್ತದೆ.",
        "This profile will be permanently removed from your device.",
        "यह प्रोफ़ाइल आपके मोबाइल से स्थायी रूप से हट जाएगी।",
        "हे प्रोफाइल तुमच्या मोबाइलवरून कायमचे काढले जाईल."
    )
    fun cancel(lang: AppLanguage) = pick(lang, "ರದ್ದು", "Cancel", "रद्द करें", "रद्द करा")
    fun delete(lang: AppLanguage) = pick(lang, "ಅಳಿಸಿ", "Delete", "हटाएं", "हटवा")
    fun whatsappUnavailable(lang: AppLanguage) = pick(
        lang,
        "WhatsApp ತೆರೆಯಲು ಸಾಧ್ಯವಾಗಲಿಲ್ಲ",
        "Could not open WhatsApp",
        "WhatsApp नहीं खुल सका",
        "WhatsApp उघडता आले नाही"
    )

    // Registration form
    fun uploadPhoto(lang: AppLanguage) = pick(lang, "ಫೋಟೋ ಅಪ್ಲೋಡ್ ಮಾಡಿ", "Upload Photo", "फ़ोटो चुनें", "फोटो निवडा")
    fun changePhoto(lang: AppLanguage) = pick(lang, "ಫೋಟೋ ಬದಲಾಯಿಸಿ", "Change Photo", "फ़ोटो बदलें", "फोटो बदला")
    fun fullName(lang: AppLanguage) = pick(lang, "ಪೂರ್ಣ ಹೆಸರು", "Full Name", "पूरा नाम", "पूर्ण नाव")
    fun brideOrGroom(lang: AppLanguage) = pick(lang, "ವಧು / ವರ", "Bride / Groom", "वधू / वर", "वधू / वर")
    fun whatsappNumber(lang: AppLanguage) = pick(lang, "WhatsApp ಮೊಬೈಲ್ ಸಂಖ್ಯೆ", "WhatsApp Mobile Number", "WhatsApp मोबाइल नंबर", "WhatsApp मोबाइल क्रमांक")
    fun familyOptional(lang: AppLanguage) = pick(lang, "ಕುಟುಂಬದ ವಿವರ (ಐಚ್ಛಿಕ)", "Family Details (Optional)", "परिवार का विवरण (वैकल्पिक)", "कुटुंबाचा तपशील (पर्यायी)")
    fun submit(lang: AppLanguage) = pick(lang, "ಸಲ್ಲಿಸಿ", "Submit Profile", "जमा करें", "नोंदवा")
    fun errRequired(lang: AppLanguage) = pick(lang, "ಮಾಹಿತಿ ನಮೂದಿಸಿ", "Please enter this field", "जानकारी भरें", "माहिती भरा")
    fun errAge(lang: AppLanguage) = pick(lang, "ವಯಸ್ಸು 21 ರಿಂದ 80 ಇರಬೇಕು", "Age must be between 21 and 80", "उम्र 21 से 80 होनी चाहिए", "वय 21 ते 80 असावे")
    fun errPhone(lang: AppLanguage) = pick(lang, "ಸರಿಯಾದ 10 ಅಂಕಿ ಮೊಬೈಲ್ ಸಂಖ್ಯೆ ನಮೂದಿಸಿ", "Enter valid 10-digit mobile number", "सही 10 अंकों का मोबाइल नंबर डालें", "योग्य 10 अंकी मोबाइल क्रमांक टाका")
    fun profileAddedSuccess(lang: AppLanguage) = pick(
        lang,
        "ಪ್ರೊಫೈಲ್ ಯಶಸ್ವಿಯಾಗಿ ಸೇರಿಸಲಾಗಿದೆ",
        "Profile added successfully",
        "प्रोफ़ाइल सफलतापूर्वक जोड़ी गई",
        "प्रोफाइल यशस्वीपणे जोडले"
    )
    fun profileDeletedSuccess(lang: AppLanguage) = pick(
        lang,
        "ಪ್ರೊಫೈಲ್ ಅಳಿಸಲಾಗಿದೆ",
        "Profile removed",
        "प्रोफ़ाइल हटाई गई",
        "प्रोफाइल काढले"
    )

    // Settings
    fun chooseLanguage(lang: AppLanguage) = pick(lang, "ಭಾಷೆ ಆಯ್ಕೆ ಮಾಡಿ", "Choose Language", "भाषा चुनें", "भाषा निवडा")
    fun welcomePage(lang: AppLanguage) = pick(lang, "ಸ್ವಾಗತ ಪುಟ", "Welcome Screen", "स्वागत पृष्ठ", "स्वागत पृष्ठ")
    fun totalProfilesLabel(lang: AppLanguage) = pick(lang, "ಒಟ್ಟು ಪ್ರೊಫೈಲ್‌ಗಳು", "Total Profiles", "कुल प्रोफ़ाइल", "एकूण प्रोफाइल")
    fun savedProfilesLabel(lang: AppLanguage) = pick(lang, "ಉಳಿಸಿದವು", "Saved", "पसंदीदा", "आवडते")
    fun addedByYouLabel(lang: AppLanguage) = pick(lang, "ನೀವು ಸೇರಿಸಿದವು", "Added by You", "आपके द्वारा जोड़े गए", "तुम्ही जोडलेले")
    fun localPrivacyNote(lang: AppLanguage) = pick(
        lang,
        "ಈ ಆವೃತ್ತಿಯಲ್ಲಿ ಎಲ್ಲಾ ಪ್ರೊಫೈಲ್‌ಗಳು ಮತ್ತು ಫೋಟೋಗಳು ನಿಮ್ಮ ಮೊಬೈಲ್‌ನಲ್ಲಿ ಮಾತ್ರ ಸುರಕ್ಷಿತವಾಗಿ ಉಳಿಯುತ್ತವೆ.",
        "In this version, all profiles and photos are stored securely on your device only.",
        "इस संस्करण में सभी प्रोफ़ाइल और फ़ोटो केवल आपके मोबाइल में सुरक्षित रहते हैं।",
        "या आवृत्तीत सर्व प्रोफाइल आणि फोटो फक्त तुमच्या मोबाइलमध्ये सुरक्षित राहतात."
    )

    val districts: Map<String, List<String>> = linkedMapOf(
        "all" to listOf("ಎಲ್ಲಾ ಜಿಲ್ಲೆಗಳು", "All Districts", "सभी जिले", "सर्व जिल्हे"),
        "Bengaluru" to listOf("ಬೆಂಗಳೂರು", "Bengaluru", "बेंगलुरु", "बंगळुरू"),
        "Mysuru" to listOf("ಮೈಸೂರು", "Mysuru", "मैसूर", "म्हैसूर"),
        "Bagalkot" to listOf("ಬಾಗಲಕೋಟೆ", "Bagalkot", "बागलकोट", "बागलकोट"),
        "Belagavi" to listOf("ಬೆಳಗಾವಿ", "Belagavi", "बेलगावी", "बेळगाव"),
        "Dharwad" to listOf("ಧಾರವಾಡ", "Dharwad", "धारवाड़", "धारवाड"),
        "Shivamogga" to listOf("ಶಿವಮೊಗ್ಗ", "Shivamogga", "शिवमोग्गा", "शिवमोग्गा"),
        "Hassan" to listOf("ಹಾಸನ", "Hassan", "हासन", "हासन"),
        "Mandya" to listOf("ಮಂಡ್ಯ", "Mandya", "मंड्या", "मंड्या"),
        "Vijayapura" to listOf("ವಿಜಯಪುರ", "Vijayapura", "विजयपुर", "विजयपूर"),
        "Chitradurga" to listOf("ಚಿತ್ರದುರ್ಗ", "Chitradurga", "चित्रदुर्ग", "चित्रदुर्ग"),
        "Ballari" to listOf("ಬಳ್ಳಾರಿ", "Ballari", "बल्लारी", "बल्लारी"),
        "Other" to listOf("ಇತರೆ", "Other", "अन्य", "इतर")
    )

    val communities: Map<String, List<String>> = linkedMapOf(
        "all" to listOf("ಎಲ್ಲಾ ಸಮುದಾಯಗಳು", "All Communities", "सभी समुदाय", "सर्व समाज"),
        "Vishwakarma" to listOf("ವಿಶ್ವಕರ್ಮ", "Vishwakarma", "विश्वकर्मा", "विश्वकर्मा"),
        "Lingayat" to listOf("ಲಿಂಗಾಯತ", "Lingayat", "लिंगायत", "लिंगायत"),
        "Vokkaliga" to listOf("ಒಕ್ಕಲಿಗ", "Vokkaliga", "वोक्कालिगा", "वोक्कलिगा"),
        "Kuruba" to listOf("ಕುರುಬ", "Kuruba", "कुरुबा", "कुरुबा"),
        "Brahmin" to listOf("ಬ್ರಾಹ್ಮಣ", "Brahmin", "ब्राह्मण", "ब्राह्मण"),
        "Gowda" to listOf("ಗೌಡ", "Gowda", "गौड़ा", "गौडा"),
        "Maratha" to listOf("ಮರಾಠ", "Maratha", "मराठा", "मराठा"),
        "SC" to listOf("ಎಸ್‌ಸಿ", "SC", "एससी", "एससी"),
        "ST" to listOf("ಎಸ್‌ಟಿ", "ST", "एसटी", "एसटी"),
        "Other" to listOf("ಇತರೆ", "Other", "अन्य", "इतर")
    )

    fun districtLabel(key: String, lang: AppLanguage): String =
        districts[key]?.getOrNull(lang.ordinal) ?: key

    fun communityLabel(key: String, lang: AppLanguage): String =
        communities[key]?.getOrNull(lang.ordinal) ?: key

    fun selectableDistricts(): Map<String, List<String>> =
        districts.filterKeys { it != "all" }

    fun selectableCommunities(): Map<String, List<String>> =
        communities.filterKeys { it != "all" }
}
