package com.ohgiraffers.section05.adapter.basic.distanceclass.start;

public class DistanceClassAdapter extends MeterMapApi implements Distance{

    @Override
    public double kilometers(String from, String to){
        return distanceInMeters(from, to) / 1000.0;
    }
}
