package com.example.cameraemotiondiary.view

import android.Manifest
import android.content.ContentValues
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.View
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.databinding.FragmentServerSuccessBinding
import com.example.cameraemotiondiary.network.RetrofitInstance
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

class ServerSuccessFragment : Fragment(R.layout.fragment_server_success) {

    private lateinit var binding: FragmentServerSuccessBinding

    private lateinit var takePictureLauncher: ActivityResultLauncher<Uri>
    private lateinit var takeVideoLauncher: ActivityResultLauncher<Uri>

    private var imageUri: Uri? = null
    private var videoUri: Uri? = null

    private val CAMERA_PERMISSION = Manifest.permission.CAMERA
    private val PERMISSION_REQUEST_CODE = 1001

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentServerSuccessBinding.bind(view)
        fetchCameraData()
        initListeners()
    }

    private fun fetchCameraData() {
        // 사진 촬영 결과 받기
        takePictureLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                imageUri?.let { uri ->
                    // 촬영된 사진 uri 사용
                    Log.e("LOCAL DIRECTORY(picture)", "사진 저장 위치: $uri")
                    uploadFileToServer(uri, "image/jpeg")
                }
            }
        }

        // 동영상 촬영 결과 받기
        takeVideoLauncher = registerForActivityResult(ActivityResultContracts.CaptureVideo()) { success ->
            if (success) {
                videoUri?.let { uri ->
                    // 촬영된 영상 uri 사용
                    Log.e("LOCAL DIRECTORY(video)", "영상 저장 위치: $uri")
                    uploadFileToServer(uri, "video/mp4")
                }
            }
        }
    }

    private fun initListeners() = with(binding) {
        ivServerSuccessCamera.setOnClickListener {
            checkCameraPermissionAndOpenCamera()
        }
    }

    // 사진 촬영
    private fun openCameraForImage() {
        imageUri = createImageFileUri()
        takePictureLauncher.launch(imageUri!!)
    }

    // 동영상 촬영
    private fun openCameraForVideo() {
        videoUri = createVideoFileUri()
        takeVideoLauncher.launch(videoUri!!)
    }

    // 이미지 저장할 파일 경로 Uri
    private fun createImageFileUri(): Uri {
        val contentValues = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, "photo_${System.currentTimeMillis()}.jpg")
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
        }
        return requireContext().contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            contentValues
        )!!
    }

    // 동영상 저장할 파일 경로 Uri
    private fun createVideoFileUri(): Uri {
        val contentValues = ContentValues().apply {
            put(MediaStore.Video.Media.DISPLAY_NAME, "video_${System.currentTimeMillis()}.mp4")
            put(MediaStore.Video.Media.MIME_TYPE, "video/mp4")
        }
        return requireContext().contentResolver.insert(
            MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
            contentValues
        )!!
    }

    // 카메라 권한 요청 메소드
    private fun checkCameraPermissionAndOpenCamera() {
        if (ContextCompat.checkSelfPermission(requireContext(), CAMERA_PERMISSION)
            != PackageManager.PERMISSION_GRANTED
        ) {
            // 권한 요청
            ActivityCompat.requestPermissions(requireActivity(),
                arrayOf(CAMERA_PERMISSION),
                PERMISSION_REQUEST_CODE
            )
        } else {
            // 권한 있음 → 카메라 실행
            openCameraForVideo()
        }
    }

    // Uri -> ByteArray 변환
    private fun getBytesFromUri(uri: Uri): ByteArray {
        return requireContext().contentResolver.openInputStream(uri)?.use { it.readBytes() } ?: ByteArray(0)
    }

    // 파일을 서버에 업로드
    // MultipartBody.Part 로 보냄
    private fun uploadFileToServer(uri: Uri, mimeType: String) {
        val bytes = getBytesFromUri(uri) // Uri → Bytes
        val requestFile = bytes.toRequestBody(mimeType.toMediaTypeOrNull()) // Bytes → RequestBody
        val body = MultipartBody.Part.createFormData(
            "file",
            "upload_${System.currentTimeMillis()}",
            requestFile
        )
    }

}