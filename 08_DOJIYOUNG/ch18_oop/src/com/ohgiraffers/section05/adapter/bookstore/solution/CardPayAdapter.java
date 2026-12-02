package com.ohgiraffers.section05.adapter.bookstore.solution;

import com.ohgiraffers.external.cardpay.CardPayClient;

public class CardPayAdapter implements PaymentGateway{
    private CardPayClient cardPayClient = new CardPayClient();
    @Override
    public String pay(Customer customer, int amount) {
        return cardPayClient.approve("1111-2222-3333-4444", amount);
    }
}
