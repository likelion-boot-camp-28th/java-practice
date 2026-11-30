package com.ohgiraffers.level01.basic.discount.run;

import com.ohgiraffers.level01.basic.discount.model.DiscountCalculator;
import com.ohgiraffers.level01.basic.discount.model.TenPercentDiscount;

public class Application {
    public static void main(String[] args) {
        TenPercentDiscount tenPercentDiscount = new TenPercentDiscount();
        int count = 25000;
        System.out.println("구현 클래스 : " + tenPercentDiscount.calculate(count) + "원");
        DiscountCalculator discountCalculator = new DiscountCalculator() {
            @Override
            public int calculate(int price) {
                return price - price * 10 / 100;
            }
        };
        System.out.println("익명 클래스 : " + discountCalculator.calculate(count) + "원");

        DiscountCalculator lambda = price -> price - price * 10 / 100;
        System.out.println("람다식 : " + lambda.calculate((count)) + "원");

        DiscountCalculator calculator = price -> price - 3000;
        System.out.println("3000원 할인 : " + calculator.calculate(count) + "원");
    }
}
