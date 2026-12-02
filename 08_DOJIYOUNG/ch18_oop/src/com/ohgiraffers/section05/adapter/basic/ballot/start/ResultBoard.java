package com.ohgiraffers.section05.adapter.basic.ballot.start;

/* VoteResult 인터페이스만 알고 결과를 보여 준다. 이 파일은 고치지 않는다. */
public class ResultBoard {

    public void show(VoteResult result) {
        System.out.println("결과판: " + result.summary());
    }
}