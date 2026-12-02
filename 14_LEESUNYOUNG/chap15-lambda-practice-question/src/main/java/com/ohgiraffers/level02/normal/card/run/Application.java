package com.ohgiraffers.level02.normal.card.run;

import com.ohgiraffers.level02.normal.card.model.StudentCard;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

public class Application {
    public static void main(String[] args) {
        Function<String, Integer> toNumber = Integer::parseInt;
        BiFunction<String, String, Boolean> isSame = String::equals;
        Function<String, StudentCard> makeCard = StudentCard::new;
        Consumer<StudentCard> print = System.out::println;

        String[] studentNo = {"20250013", "20240107", "20250021"};
        System.out.println("학번 숫자 : " +toNumber.apply(studentNo[0]));
        System.out.println("같은 학번인가 : " + isSame.apply(studentNo[0], studentNo[2]));
        for (String no : studentNo){
            StudentCard card = makeCard.apply(no);
            print.accept(card);
        }
    }
}
