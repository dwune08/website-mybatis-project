package com.spring.website.board.mapper;

import com.spring.website.board.dto.BoardDTO;
import com.spring.website.board.service.BoardService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.Optional;

@MybatisTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Slf4j
public class BoardMapperTests {
    @Autowired
    private BoardMapper boardMapper;

    @Test
    public void BoardMapperTest() {
        boardMapper.boardList().forEach(boardDTO -> log.info(boardDTO.toString()));
    }

    @Test
    public void BoardInsertTest() {
        BoardDTO boardDTO = new BoardDTO();
        boardDTO.setBoardName("김철수");
        boardDTO.setBoardTitle("용기가 필요할 때");
        boardDTO.setBoardContent("도중에 포기하지 말라. 망설이지 말라. 최후의 성공을 거둘 때까지 밀고 나가자.");
        boardDTO.setBoardPasswd("1234");

        int count = boardMapper.boardInsert(boardDTO);

        log.info("입력된 행의 수: {}", count);
    }

    @Test
    public void readCntUpdateTest() {
        int boardNumber = 1;
        int count = boardMapper.readCntUpdate(boardNumber);
        log.info("수정된 행의 수 : {}", count);
    }

    @Test
    public void boardDetailTest() {
        int boardNumber = 1;
        boardMapper.readCntUpdate(boardNumber);
        Optional<BoardDTO> optionalBoard = boardMapper.boardDetail(boardNumber);
        log.info("데이터 존재 여부: {}", optionalBoard.isPresent());
        optionalBoard.ifPresent(boardDTO -> log.info("데이터 조회: {}", boardDTO));
    }
}