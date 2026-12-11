package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farm_diary")
data class FarmDiaryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val cropName: String,
    val activityTitle: String, // ဥပမာ - မြေပြုပြင်ခြင်း၊ မျိုးစေ့ချခြင်း၊ မြေဩဇာကျွေးခြင်း၊ ပိုးသတ်ဆေးဖျန်းခြင်း
    val date: String,
    val notes: String,
    val isCompleted: Boolean = false
)
