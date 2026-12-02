package com.ohgiraffers.section05.adapter.basic.distance.start;

// TODO 단계 3: 클래스 선언에 implements Distance를 붙이고, kilometers 위에 @Override를 붙인다
public class DistanceAdapter implements Distance{

    // TODO 단계 1: MeterMapApi 필드 api와, api를 받는 생성자를 만든다
    MeterMapApi api;

    public DistanceAdapter(MeterMapApi api) {
        this.api = api;
    }


    // TODO 단계 2: api.distanceInMeters(from, to) / 1000.0을 돌려주는 double kilometers(String from, String to) 메소드를 만든다
    @Override
    public double kilometers(String from, String to){
        return api.distanceInMeters(from, to) / 1000.0;
    }
}