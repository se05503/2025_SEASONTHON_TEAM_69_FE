package com.example.cameraemotiondiary.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.databinding.FragmentTodayDiaryBinding

class TodayDiaryFragment : Fragment(R.layout.fragment_today_diary) {

    private lateinit var binding: FragmentTodayDiaryBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentTodayDiaryBinding.bind(view)
    }

}