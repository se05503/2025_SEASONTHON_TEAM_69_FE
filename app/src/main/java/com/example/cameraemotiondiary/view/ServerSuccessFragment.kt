package com.example.cameraemotiondiary.view

import android.Manifest
import android.content.ContentValues
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.media.MediaMetadataRetriever
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.databinding.FragmentServerSuccessBinding
import com.example.cameraemotiondiary.network.RetrofitInstance
import com.example.cameraemotiondiary.viewmodel.RecordViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Call
import java.io.File
import java.io.FileOutputStream
import retrofit2.Callback
import retrofit2.Response
import kotlin.getValue
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class ServerSuccessFragment : Fragment(R.layout.fragment_server_success) {

    private lateinit var binding: FragmentServerSuccessBinding
    private val recordViewModel: RecordViewModel by activityViewModels()

    private lateinit var takePictureLauncher: ActivityResultLauncher<Uri>
    private lateinit var takeVideoLauncher: ActivityResultLauncher<Uri>

    private var imageUri: Uri? = null
    private var videoUri: Uri? = null

    private val CAMERA_PERMISSION = Manifest.permission.CAMERA
    private val PERMISSION_REQUEST_CODE = 1001

    private lateinit var videoRecord: MultipartBody.Part
    private lateinit var thumbnailImage: MultipartBody.Part

    private var mediaPlayer: MediaPlayer? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentServerSuccessBinding.bind(view)
        Log.e("TEST", recordViewModel.voiceUrl!!)
        initViews()
        fetchCameraData()
        initListeners()
    }

    private fun initViews() = with(binding) {
        requireActivity().findViewById<BottomNavigationView>(R.id.bottom_navigation_view).isVisible = false
    }

    private fun fetchCameraData() {
        // 사진 촬영 결과 받기
        takePictureLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                imageUri?.let { uri ->
                    Log.e("LOCAL DIRECTORY(picture)", "사진 저장 위치: $uri") // 로컬 위치
                    getFileFromVideoUri(uri, "image/jpeg")
                }
            }
        }

        // 동영상 촬영 결과 받기
        takeVideoLauncher = registerForActivityResult(ActivityResultContracts.CaptureVideo()) { success ->
            if (success) {
                videoUri?.let { uri ->
                    // 1. 영상 보내기
                    getFileFromVideoUri(uri, "video/mp4")
                    // 2. 썸네일 추출해서 사진 보내기
                    val thumbnail = extractThumbnailFromVideo(uri)
                    thumbnail?.let { uploadVideoAndThumbnailToServer(it) }
                }
            }
        }
    }

    private fun initListeners() = with(binding) {
        ivServerSuccessCamera.setOnClickListener {
            checkCameraPermissionAndOpenCamera()
//            findNavController().navigate(R.id.action_serverSuccessFragment_to_navigation_emotion_archive)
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
        lifecycleScope.launch {
            delay(3500) // 3.5초 뒤 실행
            playAudio(recordViewModel.voiceUrl!!) // 음원 재생하기
        }
    }

    // 음원 재생하기
    private fun playAudio(url: String) {
        mediaPlayer = MediaPlayer().apply {
            setDataSource(url)
            setOnPreparedListener { start() } // 준비 완료되면 재생
            setOnCompletionListener { release() } // 완료 후 리소스 해제
            prepareAsync() // 비동기 준비
        }
    }

    // 음원 멈추기
    private fun stopAudio() {
        mediaPlayer?.apply {
            if (isPlaying) stop()
            release()
        }
        mediaPlayer = null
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
    // mimeType: video/mp4
    private fun getFileFromVideoUri(uri: Uri, mimeType: String) {
        val bytes = getBytesFromUri(uri) // Uri → Bytes
        val requestFile = bytes.toRequestBody(mimeType.toMediaTypeOrNull()) // Bytes → RequestBody
        videoRecord = MultipartBody.Part.createFormData(
            "file",
            "upload_${System.currentTimeMillis()}",
            requestFile
        )
    }

    // 영상에서 썸네일 추출하기(Uri → Bitmap)
    private fun extractThumbnailFromVideo(videoUri: Uri): Bitmap? {
        val retriever = MediaMetadataRetriever()
        return try {
            retriever.setDataSource(requireContext(), videoUri)
            retriever.getFrameAtTime(0, MediaMetadataRetriever.OPTION_CLOSEST) // 첫 프레임
        } catch (e: Exception) {
            e.printStackTrace()
            null
        } finally {
            retriever.release()
        }
    }

    // Bitmap → File
    private fun bitmapToFile(bitmap: Bitmap, fileName: String): File {
        val file = File(requireContext().cacheDir, fileName)
        FileOutputStream(file).use { out ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
        }
        return file
    }

    // 영상, 썸네일 서버로 보내기
    private fun uploadVideoAndThumbnailToServer(bitmap: Bitmap) {
        val file = bitmapToFile(bitmap, "thumbnail_${System.currentTimeMillis()}.jpg")
        val requestFile = file.asRequestBody("image/jpeg".toMediaTypeOrNull())
        thumbnailImage = MultipartBody.Part.createFormData(
            "file",
            file.name,
            requestFile
        )

        RetrofitInstance.networkService.uploadVideoAndThumbnail(
            videoFile = videoRecord,
            videoThumbnail = thumbnailImage
        ).enqueue(object: Callback<Any> {
            override fun onResponse(
                p0: Call<in Any>,
                p1: Response<in Any>
            ) {
                if(p1.isSuccessful) {
                    Toast.makeText(context, "서버 전달 성공!", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.action_serverSuccessFragment_to_navigation_emotion_archive)
                }
            }

            override fun onFailure(p0: Call<in Any>, p1: Throwable) {
                Toast.makeText(context, "${p1.message}", Toast.LENGTH_SHORT).show()
            }

        })

    }

    override fun onDestroyView() {
        super.onDestroyView()
        stopAudio()
    }
}