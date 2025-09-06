package com.example.cameraemotiondiary.network

import com.example.cameraemotiondiary.model.DiaryRequest
import com.example.cameraemotiondiary.model.DiaryResponse
import com.example.cameraemotiondiary.model.LoginRequest
import com.example.cameraemotiondiary.model.LoginResponse
import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface NetworkService {

    // 카카오 로그인 API
    @POST("auth/kakao/login")
    fun requestUserLogin(
        @Body loginRequest: LoginRequest
    ): Call<LoginResponse>

    // 서버에 일기 전달하기
    @POST("upload/diary")
    fun uploadDiaryInfo(
        @Body diaryRequest: DiaryRequest
    ): Call<DiaryResponse>

    // 서버로 영상, 사진 썸네일 보내기
    @Multipart
    @POST("upload/video")
    fun uploadVideoAndThumbnail(
        @Part videoFile: MultipartBody.Part,
        @Part videoThumbnail: MultipartBody.Part
    ): Call<Any>
}