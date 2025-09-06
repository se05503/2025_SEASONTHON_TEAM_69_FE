package com.example.cameraemotiondiary.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.cameraemotiondiary.databinding.ItemEmotionRecordBinding
import com.example.cameraemotiondiary.model.RecordModel
import com.example.cameraemotiondiary.view.dialog.EmotionRecordDialog

class EmotionRecordAdapter(
    private val fragmentManager: FragmentManager,
): ListAdapter<RecordModel, EmotionRecordAdapter.EmotionRecordViewHolder>(differ) {

    inner class EmotionRecordViewHolder(private val binding: ItemEmotionRecordBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(item: RecordModel) {
            bindViews(item)
            bindListeners(item)
        }

        private fun bindViews(item: RecordModel) = with(binding) {
            tvEmotionRecordDatetime.text = "${item.date.monthValue}/${item.date.dayOfMonth}"
            Glide.with(ivEmotionRecordThumbnail).load(item.thumbnailImage).into(ivEmotionRecordThumbnail)
            tvEmotionRecordTitle.text = item.title
        }

        private fun bindListeners(item: RecordModel) = with(binding) {
            cvEmotionRecordThumbnail.setOnClickListener {
                // TODO: 녹화 동영상 재생
            }
            cvEmotionRecordDescription.setOnClickListener {
                val emotionRecordDialog = EmotionRecordDialog(item)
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
        val differ = object : DiffUtil.ItemCallback<RecordModel>() {
            override fun areContentsTheSame(oldItem: RecordModel, newItem: RecordModel): Boolean {
                return oldItem == newItem
            }

            override fun areItemsTheSame(oldItem: RecordModel, newItem: RecordModel): Boolean {
                return oldItem.id == newItem.id
            }
        }
    }

}