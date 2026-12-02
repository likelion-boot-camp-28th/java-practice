package com.ohgiraffers.section05.adapter.basic.distanceclass.start;

/* Distance 인터페이스만 알고 거리를 보여 준다. 이 파일은 고치지 않는다. */
public class RouteBoard {

    public void show(Distance distance, String from, String to) {
        System.out.println(from + "-" + to + " 거리: " + distance.kilometers(from, to) + "km");
    }
}