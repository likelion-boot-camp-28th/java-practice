package com.ohgiraffers.section05.adapter.basic.distanceclass.start;

public class Application {

    public static void main(String[] args) {

        /* DistanceAdapter가 미터를 킬로미터로 바꿔 주므로 RouteBoard는 그대로 쓴다. */
        MeterMapApi api = new MeterMapApi();
        System.out.println("외부 라이브러리 거리(미터): " + api.distanceInMeters("서울", "대전"));

        RouteBoard board = new RouteBoard();
        board.show(new DistanceAdapter(api), "서울", "대전");

        DistanceClassAdapter classAdapter = new DistanceClassAdapter();
        board.show(classAdapter, "서울", "대전");

        System.out.println("물려받은 메소드로 잰 거리: " + classAdapter.distanceInMeters("서울", "대전"));
    }
}