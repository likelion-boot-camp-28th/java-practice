package com.ohgiraffers.section05.adapter.basic.ballot.start;

// TODO 단계 3: 클래스 선언에 implements VoteResult를 붙이고, summary 위에 @Override를 붙인다
public class BallotAdapter implements VoteResult {

    // TODO 단계 1: BallotBoxLib 필드 box와, box를 받는 생성자를 만든다
    BallotBoxLib box ;

    public BallotAdapter(BallotBoxLib box) {
        this.box = box;
    }

    // TODO 단계 2: "투표 수 N표" 글자를 돌려주는 String summary() 메소드를 만든다
    @Override
    public String summary(){
        return "투표 수 " + box.getCount() + "표";
    }
}