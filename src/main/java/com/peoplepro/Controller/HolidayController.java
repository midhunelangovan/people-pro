package com.peoplepro.Controller;

import com.peoplepro.DataModel.Holiday;
import com.peoplepro.Entity.HolidayEntity;
import kals.com.core.controller.implementation.AbstractRestApiController;
import kals.com.core.service.AbstractCrudService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/holidays")
public class HolidayController extends AbstractRestApiController<HolidayEntity, Holiday, Long> {

    protected HolidayController(AbstractCrudService<HolidayEntity, Holiday, Long> service) {
        super(service);
    }
}
