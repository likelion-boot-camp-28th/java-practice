package com.ohgiraffers.external.easypay;

/* 가상 간편결제 회사가 제공하는 라이브러리라고 가정한다. 우리 코드에서 고칠 수 없는 코드다. */
public class EasyPayApi {

    public static final int SUCCESS = 0;
    public static final int FAIL = 1;

    /* 결제에 성공하면 0을, 실패하면 1을 반환한다. 금액은 long, 사용자 아이디는 두 번째 인자다. */
    public int requestPayment(long amountWon, String userId) {

        if (userId == null || amountWon <= 0) {
            return FAIL;
        }
        return SUCCESS;
    }
}