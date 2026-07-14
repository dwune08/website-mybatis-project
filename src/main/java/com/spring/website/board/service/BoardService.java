package com.spring.website.board.service;

import com.spring.website.board.dto.BoardDTO;
import com.spring.website.common.dto.PageRequestDTO;
import com.spring.website.common.dto.PageResponseDTO;

import java.util.List;

public interface BoardService {
    List<BoardDTO> boardList();
    PageResponseDTO<BoardDTO> selectBoardList(PageRequestDTO pageRequestDTO);
    int boardInsert(BoardDTO boardDTO);
    BoardDTO boardDetail(int boardNumber);
    BoardDTO updateForm(int boardNumber);
    int boardUpdate(BoardDTO boardDTO);
    int boardDelete(int boardNumber);
    boolean passwordConfirm(BoardDTO boardDTO);
}