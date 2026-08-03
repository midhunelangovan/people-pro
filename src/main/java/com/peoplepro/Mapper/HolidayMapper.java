package com.peoplepro.Mapper;

import com.peoplepro.DataModel.Holiday;
import com.peoplepro.Entity.HolidayEntity;
import kals.com.core.mapper.BaseMapper;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface HolidayMapper extends BaseMapper<HolidayEntity, Holiday> {
}
