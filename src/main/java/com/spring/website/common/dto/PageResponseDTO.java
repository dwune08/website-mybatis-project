package com.spring.website.common.dto;

import lombok.Getter;
import lombok.ToString;

import java.util.List;

@Getter
@ToString
public class PageResponseDTO<E> {
    private final List<E> list;
    private final PageRequestDTO pageRequestDTO;

    public PageResponseDTO(List<E> list, PageRequestDTO pageRequestDTO) {
        this.list = list;
        this.pageRequestDTO = pageRequestDTO;
    }
}
