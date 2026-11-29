package com.ohgiraffers.hw2.model.comparator;

import com.ohgiraffers.hw2.model.dto.BoardDTO;

import java.util.Comparator;

public class DescBoardDate implements Comparator<BoardDTO> {
    public int compare(BoardDTO b1, BoardDTO b2) {
        return b2.getBoardDate().compareTo(b1.getBoardDate());
    }
}
