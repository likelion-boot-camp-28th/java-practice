package com.ohgiraffers.section05.adapter.example;

/* Weather 인터페이스만 알고 기온을 보여 준다. 화씨 라이브러리가 있다는 것은 모른다. */
public class WeatherBoard {

    public void show(Weather weather) {
        System.out.println("현재 기온: " + weather.celsius() + "도");
    }
}