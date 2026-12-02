package com.ohgiraffers.section05.adapter.basic.distance.start;

public class Application {

    public static void main(String[] args) {

        /* 지도 라이브러리는 미터(int)를, RouteBoard는 킬로미터(double)를 쓴다. 지금은 둘을 이을 수 없다. */
        MeterMapApi api = new MeterMapApi();
        System.out.println("외부 라이브러리 거리(미터): " + api.distanceInMeters("서울", "대전"));

        // TODO 단계 4: RouteBoard를 만들고 show에 new DistanceAdapter(api)를 넘겨 서울-대전 거리를 보여 준다
        RouteBoard board = new RouteBoard();
        board.show(new DistanceAdapter(api),"서울","대전");
    }
}