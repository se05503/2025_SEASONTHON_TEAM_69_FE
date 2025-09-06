package com.example.cameraemotiondiary.model

import java.time.LocalDateTime

data class UserModel(
    val id: Long = 0L,
    val email: String = "",
    val nickname: String = "",
    val profileImageUrl: String = "",
    val thumbnailImageUrl: String = "",
    val date: LocalDateTime = LocalDateTime.now()
)
