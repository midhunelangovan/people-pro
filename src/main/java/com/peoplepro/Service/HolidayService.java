package com.peoplepro.Service;

import com.peoplepro.DataModel.Holiday;
import com.peoplepro.Entity.HolidayEntity;
import com.peoplepro.Mapper.HolidayMapper;
import com.peoplepro.Repository.HolidayRepository;
import kals.com.core.mapper.BaseMapper;
import kals.com.core.repository.AbstractBaseRepository;
import kals.com.core.service.AbstractCrudService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;

@Slf4j
@Service
public class HolidayService extends AbstractCrudService<HolidayEntity, Holiday, Long> {

    private final HolidayRepository holidayRepository;
    private final HolidayMapper holidayMapper;

    public HolidayService(AbstractBaseRepository<HolidayEntity, Long> repository, BaseMapper<HolidayEntity, Holiday> mapper, HolidayRepository holidayRepository, HolidayMapper holidayMapper) {
        super(repository, mapper);
        this.holidayRepository = holidayRepository;
        this.holidayMapper = holidayMapper;
    }

    public Holiday getHolidayByDate(ZonedDateTime date) {
        log.info("Fetching holiday for date: {}", date);
        HolidayEntity holidayEntity = holidayRepository.findHolidayByDate(date);
        return holidayMapper.toDto(holidayEntity);
    }

    @Override
    public void beforeUpdate(Long id, Holiday dto) {
        dto.setId(id);
    }

}
