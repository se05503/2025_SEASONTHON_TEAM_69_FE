package com.example.cameraemotiondiary.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.cameraemotiondiary.databinding.ItemEmotionRecordBinding
import com.example.cameraemotiondiary.model.RecordItem

class EmotionRecordAdapter: ListAdapter<RecordItem, EmotionRecordAdapter.EmotionRecordViewHolder>(differ) {

    inner class EmotionRecordViewHolder(private val binding: ItemEmotionRecordBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(item: RecordItem) = with(binding) {
            tvEmotionRecordDatetime.text = item.datetime
            ivEmotionRecordThumbnail.setImageResource(item.thumbnail)
            tvEmotionRecordTitle.text = item.description.title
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