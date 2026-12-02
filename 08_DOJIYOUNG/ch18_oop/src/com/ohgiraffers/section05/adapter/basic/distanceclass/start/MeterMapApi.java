package com.ohgiraffers.section05.adapter.basic.distanceclass.start;

/* 다른 회사가 만든 지도 라이브러리라고 가정한다. 거리를 미터(int)로 돌려준다. 이 파일은 고치지 않는다. */
public class MeterMapApi {

    public int distanceInMeters(String from, String to) {
        if (from.equals("서울") && to.equals("대전")) {
            return 140500;
        }
        return 0;
    }
}