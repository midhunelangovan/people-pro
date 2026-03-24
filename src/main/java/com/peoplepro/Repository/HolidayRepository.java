package com.peoplepro.Repository;

import com.peoplepro.Entity.HolidayEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.ZonedDateTime;

@Repository
public interface HolidayRepository extends JpaRepository<HolidayEntity,Long>, JpaSpecificationExecutor<HolidayEntity> {
    HolidayEntity findHolidayByDate(ZonedDateTime date);
}
