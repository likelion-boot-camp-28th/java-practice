package com.ohgiraffers.hw2.view;

import com.ohgiraffers.hw2.model.dto.BoardDTO;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputBoard {
    Scanner sc = new Scanner(System.in);

    public BoardDTO inputBoard() {
        // 게시글 등록
        List<BoardDTO> boardDTO = new ArrayList<>();
        // 글제목,작성자,글 내용(exit입력시 종료)는 각각 입력받기

        // 날짜는 따로 입력받지않고 현재날짜로 등록

        return null;
    }

    public int inputBoardNo() {
        // 글번호 입력받아 리턴
        System.out.println("글 번호 : ");
        return sc.nextInt(); //?
    }

    public String inputBoardTitle() {
//        제목을 입력받아서 리턴
        System.out.println("글 제목 : ");
        return sc.nextLine();
    }

    public String inputBoardContent() {     // 뭐가 잘못된거?
//        내용을 입력받아서 리턴
        System.out.println("글 내용 : ");
        String boardContent = sc.nextLine();
        boolean stop = false;
        while (!stop) {
            System.out.println();
            if (boardContent.equals("exit")) {
                stop = true;
                return boardContent;
            }
            return inputBoardContent();
        }
        return boardContent;
    }


}

