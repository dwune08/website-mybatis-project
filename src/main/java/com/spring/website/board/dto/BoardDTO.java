package com.spring.website.board.dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardDTO {
    private int    boardNumber;
    private String boardName;
    private String boardTitle;
    private String boardContent;
    private String boardDate;
    private String boardPasswd;
    private int    boardReadcnt;
}