package com.spring.website.common.dto;

import lombok.Getter;
import lombok.ToString;

import java.util.List;

@Getter
@ToString
public class PageResponseDTO<E> {
    private final List<E> list;
    private final PageRequestDTO pageRequestDTO;

    private final int startPage;
    private final int endPage;

    private final boolean previous;
    private final boolean next;

    private final int totalCount;
    private final int totalPage;

    public PageResponseDTO(List<E> list, PageRequestDTO pageRequestDTO, int totalCount) {
        this.list = list;
        this.pageRequestDTO = pageRequestDTO;
        this.totalCount = totalCount;

        // 한 화면에 보여줄 테이지 번호 개수를 변수화 (기본값 10)
        int navigateSize = 10;

        int tempEnd = (int) (Math.ceil(pageRequestDTO.getPage() / (double) navigateSize)) * navigateSize;
        /* Math.ceil() 메서드는 소수점을 몰림으로 처리하기 때문에 다음과 같은 상황이 가능하다.
        1페이지의 경우 : Math.ceil(0.1)
        2페이지의 경무 : Math.ceil(0.2)
        10페이지의 경우 : Math.ceil(1.0) * 10 = 10
        11페이지의 경무 : Math.ceil(1.1) * 10 = 20 */

        this.startPage = tempEnd - navigateSize + 1;
        this.totalPage = (int)Math.ceil((double) totalCount / pageRequestDTO.getSize());

        int realEnd = (totalPage == 0) ? 1 : totalPage;
        // this.endPage = (tempEnd > realEnd) ? realEnd : tempEnd;
        this.endPage = Math.min(tempEnd, realEnd);

        this.previous = this.startPage > 1;
        this.next = this.endPage < totalPage;
    }
}
