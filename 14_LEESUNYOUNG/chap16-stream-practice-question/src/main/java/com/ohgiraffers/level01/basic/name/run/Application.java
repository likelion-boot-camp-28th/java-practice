package com.ohgiraffers.level01.basic.name.run;

import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        List<String> names = List.of("kim","lee","park","choi","jung","yoon");
        String result = names.stream().filter(s -> s.length() >= 4).map(String::toUpperCase).sorted().collect(Collectors.joining(", "));
        boolean result2 = names.stream().anyMatch(s -> s.startsWith("k"));
        System.out.println(result);
        System.out.println("k로 시작하는 이름 있음 : " + result2);
    }
}
