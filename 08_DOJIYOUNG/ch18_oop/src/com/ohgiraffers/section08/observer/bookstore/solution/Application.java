package com.ohgiraffers.section08.observer.bookstore.solution;

public class Application {

    public static void main(String[] args) {

        /* 도서와 고객을 만든다. 고객의 숫자는 할인율(%)이다. */
        Book javaBook = new Book("자바 설계 입문", 18000, 10);
        Book algorithmBook = new Book("알고리즘 첫걸음", 22000, 3);
        Book testBook = new Book("테스트 주도 연습", 25000, 5);
        Customer hong = new Customer("홍길동", 10);
        Customer lee = new Customer("이순신", 5);
        Customer yu = new Customer("유관순", 0);

        /* 주문이 끝나면 이메일·SMS 알림을 보내고 결제 금액의 1%를 포인트로 적립한다. */
        OrderService orderService = new OrderService();
        orderService.addListener(new EmailNotifier());
        orderService.addListener(new SmsNotifier());
        orderService.addListener(order -> System.out.println("포인트 적립: " + order.getPrice() / 100));

        /*for (OrderListener listener : listeners) {
            listener.onOrderCompleted(order);
        }*/

        System.out.println("[주문 1] 홍길동");
        orderService.placeOrder(hong, javaBook, 2);

        System.out.println("[주문 2] 이순신");
        orderService.placeOrder(lee, algorithmBook, 1);

        System.out.println("[주문 3] 유관순");
        orderService.placeOrder(yu, testBook, 1);
    }
}