package com.spring.website.common.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PageRequestDTO {
    private String searchType = "";
    private String keyword = "";
}
