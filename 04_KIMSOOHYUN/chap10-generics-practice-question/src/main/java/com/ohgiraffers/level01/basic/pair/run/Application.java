package com.ohgiraffers.level01.basic.pair.run;

import com.ohgiraffers.level01.basic.pair.model.Pair;

public class Application {

    public static void main(String[] args) {
        // 1. 키와 값의 타입이 다른 Pair 세 개를 만든다
        Pair<String, Integer> kor = new Pair<>("국어", 90);
        Pair<Integer, String> one = new Pair<>(1, "일등");
        Pair<String, Boolean> attendance = new Pair<>("출석", true);
        // 2. 세 Pair를 출력한다
        System.out.println(kor);
        System.out.println(one);
        System.out.println(attendance);
        // 3. 국어 점수를 꺼내 5를 더한 값을 출력한다
        int korScore = kor.getValue();
        System.out.println("국어 점수 + 5 = " + (5 + korScore));
    }
}
