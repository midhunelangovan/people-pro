package com.peoplepro.Utils;

import com.peoplepro.UtilModel.Page;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Pageable;

@Setter
@Getter
public class PageUtil {

    public static <T> Page buildPageResponse(org.springframework.data.domain.Page<T> entity) {
        Page page = new Page();
        page.setNumber(entity.getNumber() + 1);
        page.setSize(entity.getSize());
        page.setTotalPages(entity.getTotalPages());
        page.setTotalSize(entity.getTotalElements());
        return page;
    }

    public static int calculatePageNumber(Pageable pageable) {
        return pageable.getPageNumber() > 0 ? pageable.getPageNumber() - 1 : 0;
    }
}
