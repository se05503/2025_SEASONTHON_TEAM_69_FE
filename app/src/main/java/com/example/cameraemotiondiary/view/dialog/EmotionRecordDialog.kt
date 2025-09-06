package com.example.cameraemotiondiary.view.dialog

import android.os.Bundle
import android.view.View
import androidx.fragment.app.DialogFragment
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.databinding.DialogEmotionRecordBinding

class EmotionRecordDialog: DialogFragment(R.layout.dialog_emotion_record) {

    private lateinit var binding: DialogEmotionRecordBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = DialogEmotionRecordBinding.bind(view)
        initViews()
        initListeners()
    }

    private fun initViews() = with(binding) {
        // TODO: 뷰 연결
    }

    private fun initListeners() = with(binding) {
        ivDialogEmotionRecordCancel.setOnClickListener {
            dismiss()
        }
    }

    companion object {
        const val TAG = "EmotionRecordDialog"
    }
}