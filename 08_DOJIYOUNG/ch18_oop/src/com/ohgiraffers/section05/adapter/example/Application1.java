package com.ohgiraffers.section05.adapter.example;

public class Application1 {

    public static void main(String[] args) {

        /*
         * 어댑터 패턴
         *     모양이 다른 외부 코드를 우리가 쓰는 인터페이스에 맞춰 주는 중간 클래스를 둔다.
         *     WeatherBoard는 Weather만 알고, 화씨 라이브러리는 고칠 수 없다. WeatherAdapter가 둘 사이를 맞춘다.
         * */
        FahrenheitWeatherApi api = new FahrenheitWeatherApi();
        System.out.println("외부 라이브러리 기온(화씨): " + api.getTemperatureF());

        WeatherBoard board = new WeatherBoard();
        board.show(new WeatherAdapter(api));
    }
}