package com.ohgiraffers.level02.normal.bracket.run;

import com.ohgiraffers.level02.normal.bracket.controller.BracketChecker;

import java.util.*;

public class Application {

    public static void main(String[] args) {
        // 1. 검사할 식 다섯 개를 배열에 담는다
        String[] calculator = {"(a+b)*(c-d)", "((a+b)", "(a+b))", "{[a+b]*(c)}", "(]"};

        // 2. BracketChecker로 식마다 검사해 결과를 출력한다
        BracketChecker bracketChecker = new BracketChecker();
        for (String expr : calculator) {
                System.out.println(expr + " : " + (bracketChecker.isValid(expr) ? "올바름" : "올바르지 않음"));
        }
    }
}
