package com.ohgiraffers.level02.normal.attendance.run;

import java.util.ArrayList;
import java.util.TreeMap;

public class Application {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(35);
        arrayList.add(120);
        arrayList.add(5);
        arrayList.add(90);
        arrayList.add(10);
        arrayList.add(60);
        System.out.print("기록 : ");
        arrayList.forEach(n-> System.out.print(" " +n + "분"));
        System.out.println();
        arrayList.removeIf(n -> n < 15);
        System.out.println("짧은 기록 제거 : " + arrayList);
        arrayList.replaceAll(n-> n + 10);
        System.out.println("10분 추가 : " + arrayList);
        TreeMap<String,Integer> map = new TreeMap<>();
        String[] names = {"민수", "지연", "민수", "하늘", "지연", "민수"};

        for (String name : names) {
            map.computeIfPresent(name, (k, v) -> v + 1);
            map.computeIfAbsent(name, k -> 1);
        }
        map.forEach((name, count) -> System.out.println(name + " : " + count + "회"));
        System.out.println("도윤 : " + map.getOrDefault("도윤", 0) + "회");
    }
}
