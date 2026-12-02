package com.ohgiraffers.section05.adapter.example;

public class WeatherAdapter implements Weather {
    private FahrenheitWeatherApi api;
    public WeatherAdapter(FahrenheitWeatherApi api){
        this.api  = api;
    }

    @Override
    public int celsius() {
        return (api.getTemperatureF() -32)*5/9;
    }
}
