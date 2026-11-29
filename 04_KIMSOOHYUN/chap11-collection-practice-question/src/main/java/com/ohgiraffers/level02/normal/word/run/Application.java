package com.ohgiraffers.level02.normal.word.run;

import com.ohgiraffers.level02.normal.word.controller.WordCounter;

import java.util.Map;

public class Application {

    public static void main(String[] args) {
        // 1. WordCounter로 문장의 단어별 횟수를 센다
        WordCounter wordCounter = new WordCounter();
        Map<String, Integer> words = wordCounter.count("java is fun and java is powerful java");

        // 2. 단어별 횟수를 한 줄씩 출력하면서 가장 많이 나온 단어를 찾는다
        String maxWord = "";
        int maxCount = 0;

        for (String word : words.keySet()) {
            System.out.println(word + " : " + words.get(word));
            if(maxCount < words.get(word)) {
                maxCount = words.get(word);
                maxWord = word;
            }
        }

        // 3. 가장 많이 나온 단어와 횟수를 출력한다
        System.out.println("가장 많은 단어 : " + maxWord + " (" + maxCount + "번)");
    }
}
