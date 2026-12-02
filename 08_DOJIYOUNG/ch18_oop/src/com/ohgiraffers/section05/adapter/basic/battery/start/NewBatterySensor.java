package com.ohgiraffers.section05.adapter.basic.battery.start;

/*
 * 같은 회사가 새로 낸 배터리 라이브러리라고 가정한다. 이 파일은 고치지 않는다.
 * 퍼센트를 주지 않고, 남은 용량과 전체 용량을 mAh(밀리암페어시) 단위로 따로 돌려준다.
 * */
public class NewBatterySensor {

    public int remainingMah() {
        return 3100;
    }

    public int capacityMah() {
        return 4000;
    }
}