package com.ohgiraffers.section05.adapter.basic.playtime.start;

public class Application {

    public static void main(String[] args) {

        /* 재생 라이브러리는 초(int)를, Playlist는 "N분 M초" 글자를 쓴다. */
        SecondsPlayerApi api = new SecondsPlayerApi();
        System.out.println("외부 라이브러리 길이(초): " + api.lengthInSeconds("봄날"));

        // TODO 단계 4: Playlist를 만들고 show에 new TrackLengthAdapter(api)를 넘겨 봄날과 바다의 재생 시간을 보여 준다

        Playlist playlist = new Playlist();
        TrackLength length = new TrackLengthAdapter(api);
        playlist.show(length, "봄날");
        playlist.show(length, "바다");
    }
}