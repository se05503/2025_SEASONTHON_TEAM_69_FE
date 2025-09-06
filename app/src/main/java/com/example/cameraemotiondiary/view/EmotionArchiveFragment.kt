package com.example.cameraemotiondiary.view

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.cameraemotiondiary.view.adapter.EmotionRecordAdapter
import com.example.cameraemotiondiary.R
import com.example.cameraemotiondiary.databinding.FragmentEmotionArchiveBinding
import com.example.cameraemotiondiary.model.RecordDescription
import com.example.cameraemotiondiary.model.RecordItem

class EmotionArchiveFragment : Fragment(R.layout.fragment_emotion_archive) {

    private lateinit var binding: FragmentEmotionArchiveBinding
    private lateinit var emotionRecordAdapter: EmotionRecordAdapter
    val testRecords = listOf(
        RecordItem(
            id = 1,
            datetime = "09/01",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "날씨에 대한 오늘의 느낌",
                diary = "오늘은 날씨가 맑아서 기분이 좋았다. 오랜만에 산책도 하고 여유로운 하루를 보냈다.",
                feedback = "자신을 위한 시간을 보낸 건 정말 잘한 일이야. 이런 시간은 앞으로도 필요해."
            ),
            emotionType = "happy"
        ),
        RecordItem(
            id = 2,
            datetime = "09/02",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "비가 내리는 날과 독서의 힘",
                diary = "아침부터 비가 많이 내렸다. 하루 종일 방에서 책을 읽으며 시간을 보냈다.",
                feedback = "비 오는 날에도 차분한 시간을 보낼 수 있어 좋았어."
            ),
            emotionType = "neutral"
        ),
        RecordItem(
            id = 3,
            datetime = "09/03",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "업무의 과다함과 하루의 짧은 시간",
                diary = "오늘은 일이 너무 많아서 정신이 없었다. 하루가 금방 지나가 버렸다.",
                feedback = "바쁜 하루였지만 잘 견뎌냈어. 내일은 조금 더 여유를 가져보자."
            ),
            emotionType = "sad"
        ),
        RecordItem(
            id = 4,
            datetime = "09/04",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "친구의 다정함과 음식의 소중함",
                diary = "친구와 오랜만에 만나 맛있는 음식을 먹고 많은 이야기를 나눴다.",
                feedback = "소중한 사람과의 만남은 큰 힘이 돼. 좋은 시간을 가졌구나."
            ),
            emotionType = "happy"
        ),
        RecordItem(
            id = 5,
            datetime = "09/05",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "회사에서의 나의 실수와 마무리",
                diary = "오늘은 회사에서 작은 실수를 해서 조금 속상했다. 그래도 잘 마무리했다.",
                feedback = "실수는 누구나 할 수 있어. 중요한 건 다시 일어서는 거야."
            ),
            emotionType = "sad"
        ),
        RecordItem(
            id = 6,
            datetime = "09/06",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "길가에서의 작은 소중함을 발견",
                diary = "길을 걷다가 예쁜 꽃을 발견했다. 사진으로 남겨두었다.",
                feedback = "작은 것에서도 행복을 느끼는 너의 감성이 참 좋아."
            ),
            emotionType = "happy"
        ),
        RecordItem(
            id = 7,
            datetime = "09/07",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "가끔은 이렇게 아무런 일도 없는게 좋지",
                diary = "오늘은 별다른 일 없이 조용하게 하루를 보냈다. 혼자만의 시간을 가졌다.",
                feedback = "조용한 하루도 필요해. 이렇게 쉬는 날은 너를 단단하게 만들어."
            ),
            emotionType = "neutral"
        ),
        RecordItem(
            id = 8,
            datetime = "09/08",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "출근길은 지옥길, 사람이 너무 많아",
                diary = "출근길에 지하철이 너무 붐볐다. 하루가 시작부터 힘들었다.",
                feedback = "고생 많았어. 오늘 하루는 충분히 쉬면서 에너지를 충전하자."
            ),
            emotionType = "angry"
        ),
        RecordItem(
            id = 9,
            datetime = "09/09",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "오늘의 느낌 좋은 카페 장소",
                diary = "퇴근 후 카페에서 책을 읽었다. 조용한 분위기가 마음에 들었다.",
                feedback = "좋아하는 공간에서 시간을 보내는 건 참 좋은 습관이야."
            ),
            emotionType = "neutral"
        ),
        RecordItem(
            id = 10,
            datetime = "09/10",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "팀 프로젝트의 마무리와 수고와 보람",
                diary = "팀 프로젝트가 마무리 단계에 들어갔다. 모두가 열심히 해줘서 고맙다.",
                feedback = "협력과 노력으로 얻은 성취는 값지지. 끝까지 힘내자!"
            ),
            emotionType = "happy"
        ),
        RecordItem(
            id = 11,
            datetime = "09/11",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "오늘은 에너지가 없어...",
                diary = "오늘은 유난히 피곤해서 집에 오자마자 잠들었다. 몸이 지친 것 같다.",
                feedback = "충분히 쉬어야 해. 몸이 보내는 신호를 잘 들어야 해."
            ),
            emotionType = "sad"
        ),
        RecordItem(
            id = 12,
            datetime = "09/12",
            thumbnail = R.drawable.ic_temp_thumbnail,
            description = RecordDescription(
                title = "산책과 운동, 날씨의 세박자",
                diary = "날씨가 좋아서 산책을 나갔다. 가벼운 운동이 기분 전환에 도움이 됐다.",
                feedback = "이런 작은 활동이 너를 건강하게 만들어줘. 잘했어!"
            ),
            emotionType = "happy"
        )
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentEmotionArchiveBinding.bind(view)
        emotionRecordAdapter = EmotionRecordAdapter(childFragmentManager)
        initViews()
    }

    private fun initViews() = with(binding) {
        recyclerviewEmotionArchive.layoutManager = GridLayoutManager(context, 3)
        recyclerviewEmotionArchive.adapter = emotionRecordAdapter
        emotionRecordAdapter.submitList(testRecords)
    }

}