package com.ohgiraffers.section05.adapter.basic.battery.start;

/* Battery 인터페이스만 알고 배터리 상태를 보여 준다. 이 파일은 고치지 않는다. */
public class StatusBar {

    public void show(Battery battery) {
        System.out.println("배터리: " + battery.percent() + "%");
    }
}