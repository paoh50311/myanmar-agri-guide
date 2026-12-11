package com.example.data

enum class AppLanguage {
    MYANMAR,
    PAO
}

object AppStrings {
    val translations = mapOf(
        AppLanguage.MYANMAR to mapOf(
            "app_title" to "မြန်မာ့စိုက်ပျိုးရေး လမ်းညွှန်",
            "subtitle" to "တောင်သူဦးကြီးများအတွက် အကောင်းဆုံး စိုက်ပျိုးရေးနှင့် အပင်ဆရာဝန်",
            "nav_crops" to "သီးနှံမျိုးစုံစာရင်း",
            "nav_ai" to "AI အပင်ဆရာဝန်",
            "nav_fertilizer" to "မြေဩဇာနှင့် ဆေးဖျန်းနည်း",
            "nav_diary" to "ယာခင်းမှတ်စု",
            "nav_tech" to "အဆင့်မြင့် နည်းပညာများ",
            "nav_share" to "APK မျှဝေရန်",
            "nav_download" to "အက်ပ် ဒေါင်းလုဒ်လုပ်ရန်",
            "nav_about" to "ရေးသားသူ အကြောင်း",
            "search_hint" to "သီးနှံအမည်ဖြင့် ရှာရန်...",
            "planting_season" to "စိုက်ပျိုးချိန်နှင့် ရာသီဥတု",
            "soil_type" to "မြေအမျိုးအစား",
            "seed_rate" to "မျိုးစေ့နှုန်း / ဧကနှုန်း",
            "fertilizer_guide" to "မြေဩဇာ ကျွေးမည့်အချိန်နှင့် ပမာဏ",
            "pest_guide" to "ပိုးမွှားရောဂါနှင့် အပင်ဖျန်းဆေး လမ်းညွှန်",
            "harvest_time" to "ရိတ်သိမ်းချိန်",
            "expert_tips" to "အထူးအကြံပြုချက်",
            "ask_ai_title" to "AI အပင်ဆရာဝန်ထံ မေးမြန်းရန်",
            "ask_ai_hint" to "ဥပမာ - စပါးရွက်ဝါရောဂါအတွက် ဘာဆေးဖျန်းရမလဲ...",
            "ask_button" to "မေးမည်",
            "diary_title" to "တောင်သူယာခင်း ဒိုင်ယာရီ",
            "add_task" to "မှတ်စုအသစ်ထည့်ရန်",
            "crop_name_hint" to "သီးနှံအမည်",
            "task_title_hint" to "လုပ်ငန်းအမျိုးအစား (ဥပမာ- မြေဩဇာကျွေး)",
            "notes_hint" to "အသေးစိတ်မှတ်စု",
            "save" to "သိမ်းမည်",
            "cancel" to "ပယ်ဖျက်မည်",
            "loading" to "စုံစမ်းနေပါသည်..."
        ),
        AppLanguage.PAO to mapOf(
            "app_title" to "ပအိုဝ်း စိုက်ပျိုးရေးတခြာ",
            "subtitle" to "ဗွေႏတောင်သူသီးအတာႏ အဟဝ်သွတ်ꩻ စိုက်ပျိုးရေးတောမ်ႏ အပင်ဆရာႏဝွန်ႏ",
            "nav_crops" to "သီးနှံအမျိုမျို စာရင်း",
            "nav_ai" to "AI အပင်ဆရာႏဝွန်ႏ",
            "nav_fertilizer" to "ဟံႏဩဇာႏတောမ်ႏ တသီႏဖျန်းနယ်ꩻ",
            "nav_diary" to "တောင်သူမှတ်စု",
            "nav_tech" to "အဆင့်မြင့် နည်းပညာဖုံႏ",
            "nav_share" to "APK မျှဝေ",
            "nav_download" to "အက်ပ် ဒေါင်းလုဒ်",
            "nav_about" to "ရေးသားသူ အကြောင်း",
            "search_hint" to "နေးတောမ်ႏသီးနှံမဉ်ꩻ ထွမ်ႏ...",
            "planting_season" to "စိုက်ပျိုးချိန်တောမ်ႏ ရာသီဥတု",
            "soil_type" to "ဟံႏအမျိုꩻအစား",
            "seed_rate" to "စေ့ꩻအာႏ / ဧကနှုန်း",
            "fertilizer_guide" to "ဟံႏဩဇာႏ သွုံꩻအီအခိန်ႏတောမ်ႏ ပမာဏ",
            "pest_guide" to "ပိုးမွှားရောဂါ တောမ်ႏအပင်ဖျန်းတသီႏ",
            "harvest_time" to "လာဘ်ထူႏအခိန်ႏ",
            "expert_tips" to "အချက်စံႏ အကြံႏဉာဏ်ႏ",
            "ask_ai_title" to "AI အပင်ဆရာႏဝွန်ႏထျꩻ ထာꩻစံပ်မဉ်ꩻ",
            "ask_ai_hint" to "ဥပမာ - စပါးအရွက်ဝါ ရောဂါအတာႏ ဖျန်းဗာႏတသီႏမုဲင်ꩻ...",
            "ask_button" to "စံပ်ထွဉ်ႏ",
            "diary_title" to "တောင်သူလယ်ယာႏ မှတ်စု",
            "add_task" to "သော့ꩻမှတ်စုတသာ",
            "crop_name_hint" to "သီးနှံမဉ်ꩻ",
            "task_title_hint" to "မာꩻထာꩻမာꩻအမျိုꩻအစား (ဥပမာ- ဟံႏဩဇာႏသော့ꩻ)",
            "notes_hint" to "အချက်လက်စွဲ",
            "save" to "သော့ꩻသိုမ်",
            "cancel" to "အွဉ်ႏစွꩻ",
            "loading" to "ထွမ်ႏစဲစ်ဆေꩻနေ..."
        )
    )

    fun get(lang: AppLanguage, key: String): String {
        return translations[lang]?.get(key) ?: translations[AppLanguage.MYANMAR]?.get(key) ?: key
    }
}
