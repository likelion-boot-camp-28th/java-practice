package com.ohgiraffers.section05.adapter.bookstore.solution;

public interface PaymentGateway {
    String pay(Customer customer, int amount);
}
