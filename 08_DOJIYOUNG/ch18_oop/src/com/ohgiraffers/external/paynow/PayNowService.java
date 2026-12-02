package com.ohgiraffers.external.paynow;

/* 가상 결제사 PayNow가 제공하는 라이브러리라고 가정한다. 우리 코드에서 고칠 수 없는 코드다. */
public class PayNowService {

    private int transactionSeq = 1000;

    /* 결제에 성공하면 거래 번호(양수)를, 실패하면 -1을 반환한다. 금액을 먼저, 계정을 나중에 받는다. */
    public int charge(int amount, String account) {

        if (account == null || amount <= 0) {
            return -1;
        }
        transactionSeq++;
        return transactionSeq;
    }
}