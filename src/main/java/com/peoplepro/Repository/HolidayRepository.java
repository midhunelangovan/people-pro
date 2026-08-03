package com.peoplepro.Repository;

import com.peoplepro.Entity.HolidayEntity;
import kals.com.core.repository.AbstractBaseRepository;

import java.time.ZonedDateTime;

public interface HolidayRepository extends AbstractBaseRepository<HolidayEntity, Long> {
    HolidayEntity findHolidayByDate(ZonedDateTime date);
}
