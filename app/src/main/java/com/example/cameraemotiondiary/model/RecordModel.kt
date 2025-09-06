package com.example.cameraemotiondiary.model

import java.time.LocalDateTime

data class RecordModel(
    val id: Long = 0L,
    val userId: Long = 0L,
    val title: String = "",
    val diaryContent: String = "",
    val feedbackContent: String = "",
    val voiceUrl: String = "",
    val emotionType: EmotionType = EmotionType.HAPPY,
    val date: LocalDateTime = LocalDateTime.now(),
    val thumbnailImage: String = ""
)

enum class EmotionType {
    HAPPY, SAD, ANGRY
}
