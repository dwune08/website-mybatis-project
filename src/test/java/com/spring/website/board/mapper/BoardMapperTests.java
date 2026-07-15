package com.spring.website.board.mapper;

import com.spring.website.board.dto.BoardDTO;
import com.spring.website.board.service.BoardService;
import com.spring.website.common.dto.PageRequestDTO;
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

    @Test
    public void BoardUpdateTest() {
        /* 비밀번호 변경 */
        BoardDTO boardDTO = new BoardDTO();
        boardDTO.setBoardTitle("용기가 필요할 때");
        boardDTO.setBoardContent("성공은 끝이 아니며, 실패는 치명적인 것이 아니다. 중요한 것은 계속 나아가는 용기이다.");
        boardDTO.setBoardPasswd("4321");
        boardDTO.setBoardNumber(8);

        /* 비밀번호를 변경하지 않을 때
        BoardDTO boardDTO = new BoardDTO();
        boardDTO.setBoardTitle("용기가 필요할 때");
        boardDTO.setBoardContent("오늘의 작은 도전이 내일의 큰 변화를 만든다.");
        boardDTO.setBoardNumber(6);
        */

        int count = boardMapper.boardUpdate(boardDTO);
        log.info("게시판 수정된 게시물의 수: {}", count);
    }

    @Test
    public void passwordConfirmTest() {
        BoardDTO boardDTO = new BoardDTO();
        boardDTO.setBoardNumber(15);
        boardDTO.setBoardPasswd("orphe1234");

        boolean match = boardMapper.passwordConfirm(boardDTO) == 1;
        log.info("비밀번호 일치 여부: {}", match ? "일치" : "불일치");
    }

    @Test
    public void selectBoardListTest() {
        PageRequestDTO pageRequestDTO = new PageRequestDTO();
        /*pageRequestDTO.setSearchType("title");
        pageRequestDTO.setKeyword("노력");*/

        /* pageRequestDTO.setSearchType("title");
        pageRequestDTO.setKeyword("동문"); */

        pageRequestDTO.setPage(1);
        pageRequestDTO.setSize(10);

        boardMapper.selectBoardList(pageRequestDTO).forEach(boardDTO -> log.info(boardDTO.toString()));
    }
}