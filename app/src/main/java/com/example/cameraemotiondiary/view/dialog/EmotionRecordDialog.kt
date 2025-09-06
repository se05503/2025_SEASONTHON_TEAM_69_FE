package com.example.cameraemotiondiary.view.dialog

import android.os.Bundle
import android.view.View
import androidx.fragment.app.DialogFragment
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.databinding.DialogEmotionRecordBinding
import com.example.cameraemotiondiary.model.RecordModel

class EmotionRecordDialog(
    private val item: RecordModel
): DialogFragment(R.layout.dialog_emotion_record) {

    private lateinit var binding: DialogEmotionRecordBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = DialogEmotionRecordBinding.bind(view)
        initViews()
        initListeners()
    }

    private fun initViews() = with(binding) {
        tvDialogEmotionRecordDatetime.text = "${item.date.monthValue}/${item.date.dayOfMonth}"
        tvDialogEmotionRecordType.text = "감정 유형: ${item.emotionType.name}"
        tvDialogEmotionRecordDiaryTitle.text = "제목: ${item.title}"
        tvDialogEmotionRecordDiaryContent.text = item.diaryContent
        tvDialogEmotionRecordFeedbackDescription.text = item.feedbackContent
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