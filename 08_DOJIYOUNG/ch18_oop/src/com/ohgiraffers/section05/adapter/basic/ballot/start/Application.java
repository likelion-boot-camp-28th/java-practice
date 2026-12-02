package com.ohgiraffers.section05.adapter.basic.ballot.start;

public class Application {

    public static void main(String[] args) {

        /* 투표함 객체 box가 표 세 장을 받았다. */
        BallotBoxLib box = new BallotBoxLib();
        box.vote();
        box.vote();
        box.vote();
        System.out.println("투표함 기록: " + box.getCount() + "표");

        ResultBoard board = new ResultBoard();
        // TODO 단계 4: 이 줄이 box의 표 수를 보여 주도록 new BallotAdapter(box)를 넘긴다
        board.show(new BallotAdapter(box));
//        board.show(new BallotClassAdapter());
    }
}