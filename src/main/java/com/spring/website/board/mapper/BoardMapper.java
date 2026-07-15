package com.spring.website.board.mapper;

import com.spring.website.board.dto.BoardDTO;
import com.spring.website.common.dto.PageRequestDTO;
import com.spring.website.common.dto.PageResponseDTO;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Optional;

@Mapper
public interface BoardMapper {
    List<BoardDTO> boardList();
    List<BoardDTO> selectBoardList(PageRequestDTO pageRequestDTO);
    int selectBoardCount(PageRequestDTO pageRequestDTO);
    int boardInsert(BoardDTO boardDTO);
    int readCntUpdate(@Param("boardNumber") int boardNumber);
    Optional<BoardDTO> boardDetail(@Param("boardNumber") int boardNumber);
    int boardUpdate(BoardDTO boardDTO);
    int boardDelete(@Param("boardNumber") int boardNumber);
    int passwordConfirm(BoardDTO boardDTO);

    /*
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
        VALUES (#{boardName}, #{boardTitle}, #{boardContent}, #{boardPasswd})
    """)
    int boardInsert(BoardDTO boardDTO);

    @Update("UPDATE spring_board SET b_readcnt = b_readcnt + 1 WHERE b_num=#{boardNumber}")
    public int readCntUpdate(@Param("boardNumber") int boardNumber);

    @ResultMap("boardResult")
    @Select("""
        SELECT b_num, b_name, b_title, b_content,
               TO_CHAR(b_date, 'YYYY-MM-DD HH24:MI:SS') AS b_date, b_readcnt
        FROM spring_board
        WHERE b_num = #{boardNumber}
    """)
    Optional<BoardDTO> boardDetail(@Param("boardNumber") int boardNumber);

    @UpdateProvider(type = BoardSqlProvider.class, method = "updateQuery")
    int boardUpdate(BoardDTO boardDTO);

    @Delete("DELETE FROM spring_board WHERE b_num=#{boardNumber}")
    int boardDelete(@Param("boardNumber") int boardNumber);

    @Select("""
        SELECT COUNT(*)
        FROM spring_board
        WHERE b_num = #{boardNumber} AND b_pwd = #{boardPasswd}
    """)
    int passwordConfirm(BoardDTO boardDTO);

    @ResultMap("boardResult")
    @SelectProvider(type = BoardSqlProvider.class, method = "boardListQuery")
    List<BoardDTO> selectBoardList(PageRequestDTO pageRequestDTO);
    */
}