package com.example.cameraemotiondiary.model

data class DiaryRequest(
    val text: String = "",
    val gender: String = "",
    val rate: Float = 0f,
    val pitch: Float = 0f
)
