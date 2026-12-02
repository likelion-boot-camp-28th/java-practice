package com.ohgiraffers.section05.adapter.basic.battery.start;

public class Application {

    public static void main(String[] args) {

        /* StatusBar는 Battery만 안다. 어떤 라이브러리를 쓸지는 실행 클래스가 정한다. */
        StatusBar bar = new StatusBar();

        // TODO 단계 2: 새 판 센서를 감싼 어댑터를 넘기도록 이 줄을 바꾼다
        // bar.show(new LevelBatteryAdapter(new OldBatteryApi()));
        bar.show(new SensorBatteryAdapter(new NewBatterySensor()));
    }
}