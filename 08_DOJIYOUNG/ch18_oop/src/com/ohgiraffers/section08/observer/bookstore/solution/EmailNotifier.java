package com.ohgiraffers.section08.observer.bookstore.solution;

public class EmailNotifier implements OrderListener {

    @Override
    public void onOrderCompleted(Order order) {
        System.out.println("이메일 알림: " + order.getCustomer().getName() + "님 주문 " + order.getOrderNumber() + " 완료");
    }
}