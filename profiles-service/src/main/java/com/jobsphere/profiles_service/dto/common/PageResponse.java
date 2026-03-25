package com.jobsphere.profiles_service.dto.common;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PageResponse<T> {

    private List<T> content;

    private int size;
    private int page;

    private long totalElements;
    private long totalPages;

    private boolean last;
}
