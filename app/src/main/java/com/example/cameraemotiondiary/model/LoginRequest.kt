package com.example.cameraemotiondiary.model

data class LoginRequest(
    val accessToken: String = ""
)

data class LoginResponse(
    val accessToken: String = "",
    val refreshToken: String = "",
    val accessTtlSec: Long = 0L,
    val refreshTtlSec: Long = 0L,
    val user: UserModel,
    val isNew: Boolean = false, // 신규 가입이 아닌 경우
    val kakao: KakaoModel // 신규 가입인 경우
)
