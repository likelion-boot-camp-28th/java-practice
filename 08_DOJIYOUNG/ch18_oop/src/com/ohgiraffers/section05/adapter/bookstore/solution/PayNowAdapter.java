package com.ohgiraffers.section05.adapter.bookstore.solution;

import com.ohgiraffers.external.paynow.PayNowService;

public class PayNowAdapter implements PaymentGateway{

    private PayNowService payNowService = new PayNowService();

    @Override
    public String pay(Customer customer, int amount) {

        if(payNowService.charge(amount, customer.getName()) <0){
            return null;
        }
        return "PN-" + "1000";
    }
}
