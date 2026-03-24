package com.peoplepro.Mapper;

import com.peoplepro.DataModel.Holiday;
import com.peoplepro.Entity.HolidayEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface HolidayMapper {

    Holiday toDto(HolidayEntity holidayEntity);

    HolidayEntity toEntity(Holiday holiday);

    List<Holiday> toDtoList(List<HolidayEntity> holidayEntityList);

    List<HolidayEntity> toEntityList(List<Holiday> holidayList);

}
