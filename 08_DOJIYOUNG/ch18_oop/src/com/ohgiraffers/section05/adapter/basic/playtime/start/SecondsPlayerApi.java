package com.ohgiraffers.section05.adapter.basic.playtime.start;

/* 다른 회사가 만든 음악 재생 라이브러리라고 가정한다. 곡 길이를 초(int)로 돌려준다. 이 파일은 고치지 않는다. */
public class SecondsPlayerApi {

    public int lengthInSeconds(String song) {
        if (song.equals("봄날")) {
            return 205;
        }
        if (song.equals("바다")) {
            return 192;
        }
        return 0;
    }
}