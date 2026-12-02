package com.ohgiraffers.section05.adapter.bookstore.start;

import com.ohgiraffers.external.cardpay.CardPayClient;
import com.ohgiraffers.external.easypay.EasyPayApi;

public class OrderService {

    private CardPayClient cardPayClient = new CardPayClient();
    private EasyPayApi easyPayApi = new EasyPayApi();
    private int easyPaySeq = 0;

    public void placeOrder(Customer customer, Book book, int quantity, String payMethod) {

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

        String approvalNo = null;
        if (payMethod.equals("CARD")) {
            approvalNo = cardPayClient.approve("1111-2222-3333-4444", price);
        } else if (payMethod.equals("EASY")) {
            int resultCode = easyPayApi.requestPayment(price, customer.getName());
            if (resultCode == EasyPayApi.SUCCESS) {
                easyPaySeq++;
                approvalNo = "EP-" + String.format("%04d", easyPaySeq);
            }
        }

        if (approvalNo == null) {
            System.out.println("주문 결과: 결제 실패");
            return;
        }
        System.out.println("결제 승인: " + approvalNo);
        System.out.println("주문 결과: 완료");
    }
}