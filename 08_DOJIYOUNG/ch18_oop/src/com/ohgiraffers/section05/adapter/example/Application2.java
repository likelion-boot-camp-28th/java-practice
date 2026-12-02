package com.ohgiraffers.section05.adapter.example;

public class Application2 {
    public static void main(String[] args) {
        WeatherClassAdapter adapter = new WeatherClassAdapter();
        System.out.println("물려 받은 메소드로 읽은 화씨 : " +adapter.getTemperatureF());

        WeatherBoard board = new WeatherBoard();
        board.show(adapter);
    }
}
