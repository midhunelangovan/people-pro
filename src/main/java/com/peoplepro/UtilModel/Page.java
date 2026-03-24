package com.peoplepro.UtilModel;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Page {
    private long number;
    private long size;
    private long totalPages;
    private long totalSize;
}
