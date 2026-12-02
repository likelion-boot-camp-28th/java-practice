package com.ohgiraffers.section05.adapter.basic.playtime.start;

// TODO 단계 3: 클래스 선언에 implements TrackLength를 붙이고, display 위에 @Override를 붙인다
public class TrackLengthAdapter implements TrackLength{

    // TODO 단계 1: SecondsPlayerApi 필드 api와, api를 받는 생성자를 만든다
    SecondsPlayerApi api;

    public TrackLengthAdapter(SecondsPlayerApi api) {
        this.api = api;
    }


    // TODO 단계 2: 초를 "N분 M초" 글자로 바꿔 돌려주는 String display(String song) 메소드를 만든다
    @Override
    public String display (String song) {
        int seconds = api.lengthInSeconds(song);
        int m = seconds/60;
        int s = seconds%60;
        return m + "분 " + s + "초";
    }
}