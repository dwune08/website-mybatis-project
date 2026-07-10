package com.spring.website.board.mapper;

import com.spring.website.board.dto.BoardDTO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BoardMapper {

    @Results(id="boardResult", value = {
            @Result(property = "boardNumber", column = "b_num"),
            @Result(property = "boardName", column = "b_name"),
            @Result(property = "boardTitle", column = "b_title"),
            @Result(property = "boardContent", column = "b_content"),
            @Result(property = "boardDate", column = "b_date"),
            @Result(property = "boardPasswd", column = "b_pwd"),
            @Result(property = "boardReadcnt", column = "b_readcnt"),
    })

    @Select("""
        SELECT b_num, b_name, b_title, TO_CHAR(b_date, 'YYYY-MM-DD') AS b_date, b_readcnt
        FROM spring_board
        ORDER BY b_num desc
    """)
    List<BoardDTO> boardList();

    @Insert(value = """
        INSERT INTO spring_board(b_name, b_title, b_content, b_pwd)
        VALUES (#{boardDTO.boardName}, #{boardTitle, #{boardContent}, #{boardPasswd})
    """)
    @Options(useGeneratedKeys = true, keyProperty = "boardDTO.boardNumber", keyColumn = "b_num")
    int boardInsert(BoardDTO boardDTO);
}