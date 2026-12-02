package com.ohgiraffers.section05.adapter.basic.distanceclass.start;

public class DistanceAdapter implements Distance {

    private MeterMapApi api;

    public DistanceAdapter(MeterMapApi api) {
        this.api = api;
    }

    @Override
    public double kilometers(String from, String to) {
        return api.distanceInMeters(from, to) / 1000.0;
    }
}