package com.ohgiraffers.section08.observer.bookstore.solution;

public class SmsNotifier implements OrderListener {

    @Override
    public void onOrderCompleted(Order order) {
        System.out.println("SMS 알림: " + order.getCustomer().getName() + "님 주문 " + order.getOrderNumber() + " 완료");
    }
}