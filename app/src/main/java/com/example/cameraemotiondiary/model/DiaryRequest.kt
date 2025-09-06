package com.example.cameraemotiondiary.model

data class DiaryRequest(
    val userId: Long? = 0L,
    val title: String = "",
    val diaryContent: String = ""
)

data class DiaryResponse(
    val voiceUrl: String = ""
)
