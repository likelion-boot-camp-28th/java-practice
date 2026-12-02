package com.ohgiraffers.section05.adapter.basic.volume.start;

/* Volume 인터페이스만 알고 음량을 보여 준다. 이 파일은 고치지 않는다. */
public class SpeakerPanel {

    public void show(Volume volume) {
        System.out.println("음량: " + volume.percent() + "%");
    }
}