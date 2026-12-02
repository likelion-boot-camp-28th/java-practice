package com.ohgiraffers.section05.adapter.basic.volume.start;

/* 다른 회사가 만든 음량 조절 라이브러리라고 가정한다. 음량을 0~10 단계로 다룬다. 이 파일은 고치지 않는다. */
public class VolumeKnobLib {

    private int level = 3;

    public int getVolumeLevel() {
        return level;
    }

    public void setVolumeLevel(int level) {
        this.level = level;
    }
}