package com.example.cameraemotiondiary.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.cameraemotiondiary.databinding.ItemEmotionRecordBinding
import com.example.cameraemotiondiary.model.RecordItem
import com.example.cameraemotiondiary.view.dialog.EmotionRecordDialog

class EmotionRecordAdapter(
    private val fragmentManager: FragmentManager,
): ListAdapter<RecordItem, EmotionRecordAdapter.EmotionRecordViewHolder>(differ) {

    inner class EmotionRecordViewHolder(private val binding: ItemEmotionRecordBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(item: RecordItem) {
            bindViews(item)
            bindListeners(item)
        }

        private fun bindViews(item: RecordItem) = with(binding) {
            tvEmotionRecordDatetime.text = item.datetime
            ivEmotionRecordThumbnail.setImageResource(item.thumbnail)
            tvEmotionRecordTitle.text = item.description.title
        }

        private fun bindListeners(item: RecordItem) = with(binding) {
            cvEmotionRecordThumbnail.setOnClickListener {
                // TODO: 녹화 동영상 재생
            }
            cvEmotionRecordDescription.setOnClickListener {
                val emotionRecordDialog = EmotionRecordDialog()
                emotionRecordDialog.show(fragmentManager, EmotionRecordDialog.TAG)
            }
        }

    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): EmotionRecordViewHolder {
        return EmotionRecordViewHolder(ItemEmotionRecordBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(
        holder: EmotionRecordViewHolder,
        position: Int
    ) {
        holder.bind(currentList[position])
    }

    companion object {
        val differ = object : DiffUtil.ItemCallback<RecordItem>() {
            override fun areContentsTheSame(oldItem: RecordItem, newItem: RecordItem): Boolean {
                return oldItem == newItem
            }

            override fun areItemsTheSame(oldItem: RecordItem, newItem: RecordItem): Boolean {
                return oldItem.id == newItem.id
            }
        }
    }

}