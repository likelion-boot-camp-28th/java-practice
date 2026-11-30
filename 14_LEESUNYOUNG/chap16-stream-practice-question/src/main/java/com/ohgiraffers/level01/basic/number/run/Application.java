package com.ohgiraffers.level01.basic.number.run;

import java.util.List;
import java.util.stream.IntStream;

public class Application {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4,5,6,7,8,9,10);
        List<Integer> even = list.stream().filter(n -> n % 2 == 0).toList();
        System.out.println("짝수 : " + even);

        int sum = even.stream().mapToInt(n -> n*n).sum();
        System.out.println("짝수 제곱 합 : " + sum);

        long count = list.stream().filter(n->n>5).count();
        System.out.println("5보다 큰 수 : " + count + "개");

        int total = IntStream.rangeClosed(1,100).sum();
        System.out.println("1~100 합 : " + total);
    }
}
