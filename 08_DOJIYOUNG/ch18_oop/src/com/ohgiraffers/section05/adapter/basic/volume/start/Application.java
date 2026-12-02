package com.ohgiraffers.section05.adapter.basic.volume.start;

public class Application {

    public static void main(String[] args) {

        /* 음량 라이브러리는 0~10 단계를, SpeakerPanel은 0~100 퍼센트를 쓴다. */
        VolumeKnobLib knob = new VolumeKnobLib();
        System.out.println("외부 라이브러리 음량 단계: " + knob.getVolumeLevel());

        // TODO 단계 4: SpeakerPanel과 VolumeClassAdapter 객체를 만들고 show에 어댑터를 넘긴다
        SpeakerPanel panel = new SpeakerPanel();
        VolumeClassAdapter adapter = new VolumeClassAdapter();
        panel.show(adapter);

        // TODO 단계 5: 어댑터의 setVolumeLevel(7)을 부르고 다시 show에 넘긴다
        adapter.setVolumeLevel(7);
        panel.show(adapter);
    }
}