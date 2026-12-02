package com.ohgiraffers.section05.adapter.bookstore.start;

public class Application {

    public static void main(String[] args) {

        /* 도서와 고객을 만든다. 고객의 숫자는 할인율(%)이다. */
        Book javaBook = new Book("자바 설계 입문", 18000, 10);
        Book algorithmBook = new Book("알고리즘 첫걸음", 22000, 3);
        Book testBook = new Book("테스트 주도 연습", 25000, 5);
        Customer kim = new Customer("김하늘", 10);
        Customer lee = new Customer("이준호", 5);
        Customer park = new Customer("박서연", 0);

        /* 결제 수단을 문자열로 넘긴다. CARD는 카드 결제사, EASY는 간편결제 회사의 라이브러리로 결제한다. */
        OrderService orderService = new OrderService();

        System.out.println("[주문 1] 김하늘");
        orderService.placeOrder(kim, javaBook, 2, "CARD");

        System.out.println("[주문 2] 이준호");
        orderService.placeOrder(lee, algorithmBook, 1, "EASY");

        System.out.println("[주문 3] 박서연");
        orderService.placeOrder(park, testBook, 1, "CARD");
    }
}