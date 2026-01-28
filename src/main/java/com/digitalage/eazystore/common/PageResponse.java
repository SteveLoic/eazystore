package com.digitalage.eazystore.common;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse <T> {

    private List<T> content;
    private int size;
    private int number;
    private Long totalElements;
    private int totalPages;
}
