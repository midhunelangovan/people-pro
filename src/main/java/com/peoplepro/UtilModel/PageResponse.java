package com.peoplepro.UtilModel;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
public class PageResponse<T> implements Serializable {

    private Page page;
    private List<T> content;

}
