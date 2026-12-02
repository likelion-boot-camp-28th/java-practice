package com.ohgiraffers.section05.adapter.basic.playtime.start;

/* TrackLength 인터페이스만 알고 곡 길이를 보여 준다. 이 파일은 고치지 않는다. */
public class Playlist {

    public void show(TrackLength length, String song) {
        System.out.println(song + " 재생 시간: " + length.display(song));
    }
}