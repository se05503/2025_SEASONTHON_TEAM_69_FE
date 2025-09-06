package com.example.cameraemotiondiary.network

import com.example.cameraemotiondiary.model.LoginRequest
import com.example.cameraemotiondiary.model.LoginResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface NetworkService {

    // 카카오 로그인 API
    @POST("/auth/kakao/login")
    fun requestUserLogin(
        loginRequest: LoginRequest
    ): Call<LoginResponse>
}