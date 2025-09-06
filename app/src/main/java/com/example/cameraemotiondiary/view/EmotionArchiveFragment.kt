package com.example.cameraemotiondiary.view

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.cameraemotiondiary.view.adapter.EmotionRecordAdapter
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.databinding.FragmentEmotionArchiveBinding
import com.example.cameraemotiondiary.model.RecordModel
import com.example.cameraemotiondiary.network.RetrofitInstance
import com.google.android.material.bottomnavigation.BottomNavigationView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class EmotionArchiveFragment : Fragment(R.layout.fragment_emotion_archive) {

    private lateinit var binding: FragmentEmotionArchiveBinding
    private lateinit var emotionRecordAdapter: EmotionRecordAdapter
    private var remoteData: List<RecordModel>? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentEmotionArchiveBinding.bind(view)
        emotionRecordAdapter = EmotionRecordAdapter(childFragmentManager)
        fetchRemoteData()
        initViews()
    }

    private fun fetchRemoteData() = with(binding) {
        RetrofitInstance.networkService.fetchVideoList().enqueue(object: Callback<List<RecordModel>> {
            override fun onResponse(
                p0: Call<List<RecordModel>>,
                p1: Response<List<RecordModel>>
            ) {
                if(p1.isSuccessful) {
                    remoteData = p1.body()
                }
            }

            override fun onFailure(
                p0: Call<List<RecordModel>>,
                p1: Throwable
            ) {
                Toast.makeText(context, "에러: ${p1.message}", Toast.LENGTH_SHORT).show()
            }

        })
    }

    private fun initViews() = with(binding) {
        requireActivity().findViewById<BottomNavigationView>(R.id.bottom_navigation_view).isVisible = true
        recyclerviewEmotionArchive.layoutManager = GridLayoutManager(context, 3)
        recyclerviewEmotionArchive.adapter = emotionRecordAdapter
        emotionRecordAdapter.submitList(remoteData)
    }

}