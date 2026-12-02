package com.ohgiraffers.section05.adapter.example;

public class WeatherClassAdapter extends FahrenheitWeatherApi implements Weather{
    // 부모에있는 getTemperatureF 쓸수 있음
    // extends FahrenheitWeatherApi

    // implements Weather
    @Override
    public int celsius() {
        return (getTemperatureF()-32)*5/9;
    }
}
