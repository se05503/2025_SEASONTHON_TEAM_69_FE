package com.example.cameraemotiondiary.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import androidx.core.view.isVisible
import androidx.navigation.fragment.findNavController
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.databinding.FragmentTodayDiaryBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class TodayDiaryFragment : Fragment(R.layout.fragment_today_diary) {

    private lateinit var binding: FragmentTodayDiaryBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentTodayDiaryBinding.bind(view)
        initListeners()
    }
    private fun initListeners() = with(binding) {
        cvTodayDiarySubmit.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_today_diary_to_serverLoadingFragment)
            requireActivity().findViewById<BottomNavigationView>(R.id.bottom_navigation_view).isVisible = false
        }
    }

}