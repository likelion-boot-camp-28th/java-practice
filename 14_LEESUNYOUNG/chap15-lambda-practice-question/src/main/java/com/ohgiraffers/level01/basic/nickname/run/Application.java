package com.ohgiraffers.level01.basic.nickname.run;

import java.util.function.*;

public class Application {
    public static void main(String[] args) {
        Supplier<String> defaultNickname = () -> "guest";

        Predicate<String> inValid = n -> n.length() >= 3 && n.length() <= 8;

        Function<String, Integer> getLength = n -> n.length();

        UnaryOperator<String> toUpper = n -> n.toUpperCase();

        BinaryOperator<String> join = (a, b) -> a + "_" + b;

        Consumer<String> printer = s -> System.out.println(s);

        String[] nicknames = {"sky", "go", "moonlight77", "river"};
        for (String nickname : nicknames){
            if (inValid.test(nickname)){
                printer.accept(nickname + " : 사용 가능, " + getLength.apply(nickname) + "글자, " + toUpper.apply(nickname));
            }else {
                printer.accept(nickname + " : 사용 불가, 기본 닉네임 " + defaultNickname.get());
            }
        }

        printer.accept("합친 이름 : " + join.apply(toUpper.apply(nicknames[0]), toUpper.apply(nicknames[3])));
    }
}
