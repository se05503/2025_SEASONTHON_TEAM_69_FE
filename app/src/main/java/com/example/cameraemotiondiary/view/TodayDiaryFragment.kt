package com.example.cameraemotiondiary.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.navigation.fragment.findNavController
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.databinding.FragmentTodayDiaryBinding
import com.example.cameraemotiondiary.model.RecordModel
import com.google.android.material.bottomnavigation.BottomNavigationView

class TodayDiaryFragment : Fragment(R.layout.fragment_today_diary) {

    private lateinit var binding: FragmentTodayDiaryBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentTodayDiaryBinding.bind(view)
        initViews()
        initListeners()
    }

    private fun initViews() = with(binding) {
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
            val diaryRequest = RecordModel(
                title = title,
                diaryContent = content
            )
            // TODO: 서버 통신하기
            findNavController().navigate(R.id.action_navigation_today_diary_to_serverLoadingFragment)
            requireActivity().findViewById<BottomNavigationView>(R.id.bottom_navigation_view).isVisible = false
        }
    }

}