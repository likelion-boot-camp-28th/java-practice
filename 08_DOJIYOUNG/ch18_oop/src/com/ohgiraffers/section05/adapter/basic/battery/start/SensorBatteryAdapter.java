package com.ohgiraffers.section05.adapter.basic.battery.start;

public class SensorBatteryAdapter implements Battery{
    private NewBatterySensor sensor;

    public SensorBatteryAdapter(NewBatterySensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public int percent() {
        return sensor.remainingMah() * 100 / sensor.capacityMah();
    }
}
