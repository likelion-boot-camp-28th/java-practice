package com.ohgiraffers.external.cardpay;

/* 가상 카드 결제사가 제공하는 라이브러리라고 가정한다. 우리 코드에서 고칠 수 없는 코드다. */
public class CardPayClient {

    private int approvalSeq = 0;

    /* 승인되면 승인 번호를, 거절되면 null을 반환한다. */
    public String approve(String cardNo, int amount) {

        if (cardNo == null || amount <= 0) {
            return null;
        }
        approvalSeq++;
        return "CP-" + String.format("%04d", approvalSeq);
    }
}