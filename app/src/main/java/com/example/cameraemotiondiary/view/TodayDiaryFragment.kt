package com.example.cameraemotiondiary.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.viewmodel.UserViewModel
import com.example.cameraemotiondiary.databinding.FragmentTodayDiaryBinding
import com.example.cameraemotiondiary.model.DiaryRequest
import com.example.cameraemotiondiary.model.DiaryResponse
import com.example.cameraemotiondiary.model.RecordModel
import com.example.cameraemotiondiary.network.RetrofitInstance
import com.example.cameraemotiondiary.viewmodel.RecordViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import kotlin.getValue

class TodayDiaryFragment : Fragment(R.layout.fragment_today_diary) {

    private lateinit var binding: FragmentTodayDiaryBinding
    private val userViewModel: UserViewModel by activityViewModels()
    private val recordViewModel: RecordViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentTodayDiaryBinding.bind(view)
        initViews()
        initListeners()
    }

    private fun initViews() = with(binding) {
        tvTodayDiaryTitleNickname.text = "${userViewModel.userNickname}님!"
        requireActivity().findViewById<BottomNavigationView>(R.id.bottom_navigation_view).isVisible = true
    }

    private fun initListeners() = with(binding) {
        cvTodayDiaryVoiceGender.setOnClickListener {
            if(tvTodayDiaryVoiceGender.text == "남") {
                tvTodayDiaryVoiceGender.text = "여"
                cvTodayDiaryVoiceGender.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.gender_female))
            } else {
                tvTodayDiaryVoiceGender.text = "남"
                cvTodayDiaryVoiceGender.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.gender_male))
            }
        }
        cvTodayDiarySubmit.setOnClickListener {
            val title = etTodayDiaryUserTitle.text.toString()
            val content = etTodayDiaryUserContent.text.toString()
            val voiceType = tvTodayDiaryVoiceGender.text.toString()
            val diaryRequest = DiaryRequest(
                userId = userViewModel.userId,
                title = title,
                diaryContent = content
            )
            RetrofitInstance.networkService.uploadDiaryInfo(diaryRequest).enqueue(object: Callback<DiaryResponse> {
                override fun onResponse(
                    p0: Call<DiaryResponse?>,
                    p1: Response<DiaryResponse?>
                ) {
                    if(p1.isSuccessful) {
                        val response = p1.body()
                        val voiceUrl = response?.voiceUrl
                        recordViewModel.voiceUrl = voiceUrl
                        Toast.makeText(context, "서버 통신 성공", Toast.LENGTH_SHORT).show()
                        findNavController().navigate(R.id.action_navigation_today_diary_to_serverLoadingFragment)
                    }
                }

                override fun onFailure(
                    p0: Call<DiaryResponse?>,
                    p1: Throwable
                ) {
                    Toast.makeText(context, "error: ${p1.message}", Toast.LENGTH_SHORT).show()
                }

            })
        }
    }

}