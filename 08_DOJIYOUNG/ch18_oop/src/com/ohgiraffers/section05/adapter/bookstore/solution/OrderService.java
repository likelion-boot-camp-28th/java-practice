package com.ohgiraffers.section05.adapter.bookstore.solution;

import com.ohgiraffers.external.cardpay.CardPayClient;
import com.ohgiraffers.external.easypay.EasyPayApi;

public class OrderService {

    private CardPayClient cardPayClient = new CardPayClient();
    private EasyPayApi easyPayApi = new EasyPayApi();
    private int easyPaySeq = 0;

    public void placeOrder(Customer customer, Book book, int quantity, PaymentGateway paymentGateway) {

        int amount = book.getPrice() * quantity;
        int discount = amount * customer.getDiscountRate() / 100;
        int afterDiscount = amount - discount;

        int shippingFee = 3000;
        if (afterDiscount >= 30000) {
            shippingFee = 0;
        }
        int price = afterDiscount + shippingFee;
        System.out.println("결제 금액: " + price);
        System.out.println("배송비: " + shippingFee);

        // String approvalNo = null;
        String approvalNo = paymentGateway.pay(customer, price);

        if (approvalNo == null) {
            System.out.println("주문 결과: 결제 실패");
            return;
        }
        System.out.println("결제 승인: " + approvalNo);
        System.out.println("주문 결과: 완료");
    }
}