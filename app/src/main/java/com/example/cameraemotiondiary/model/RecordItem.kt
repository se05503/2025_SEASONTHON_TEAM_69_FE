package com.example.cameraemotiondiary.model

data class RecordItem(
    val id: Int,
    val datetime: String,
    val thumbnail: Int, // Int or String
    val description: RecordDescription,
    val emotionType: String
)

data class RecordDescription(
    val title: String,
    val diary: String,
    val feedback: String
)
