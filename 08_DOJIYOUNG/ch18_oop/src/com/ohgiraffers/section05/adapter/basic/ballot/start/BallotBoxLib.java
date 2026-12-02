package com.ohgiraffers.section05.adapter.basic.ballot.start;

/* 다른 회사가 만든 투표함 라이브러리라고 가정한다. 객체마다 받은 표 수를 센다. 이 파일은 고치지 않는다. */
public class BallotBoxLib {

    private int count = 0;

    public void vote() {
        count = count + 1;
    }

    public int getCount() {
        return count;
    }
}