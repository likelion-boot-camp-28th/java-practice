package com.ohgiraffers.section05.adapter.bookstore.solution;

import com.ohgiraffers.external.easypay.EasyPayApi;

public class EasyPayAdapter implements PaymentGateway {

    private EasyPayApi easyPayApi = new EasyPayApi();
    private int easyPaySeq = 0;

    @Override
    public String pay(Customer customer, int amount) {
        if(easyPayApi.requestPayment(amount, customer.getName())!= EasyPayApi.SUCCESS){
            return null;
        }
        easyPaySeq++;
        return "EP-" + String.format("%04d", easyPaySeq);
    }
}
