package com.peoplepro.Service;

import com.peoplepro.DataModel.Holiday;
import com.peoplepro.Entity.HolidayEntity;
import com.peoplepro.Mapper.HolidayMapper;
import com.peoplepro.Repository.HolidayRepository;
import com.peoplepro.UtilModel.PageResponse;
import com.peoplepro.Utils.CommonSpecification;
import com.peoplepro.Utils.PageUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class HolidayService {

    private final HolidayMapper holidayMapper;
    private final HolidayRepository holidayRepository;

    public HolidayService(HolidayMapper holidayMapper, HolidayRepository holidayRepository) {
        this.holidayMapper = holidayMapper;
        this.holidayRepository = holidayRepository;
    }

    public PageResponse<Holiday> getAllHolidays(String query, Pageable pageable) {

        pageable = pageable.withPage(PageUtil.calculatePageNumber(pageable));
        CommonSpecification<HolidayEntity> specification = new CommonSpecification<>(query);
        Page<HolidayEntity> holidayPage = holidayRepository.findAll(specification, pageable);
        List<Holiday> holidays = holidayMapper.toDtoList(holidayPage.getContent());
        PageResponse<Holiday> holidayPageResponse = new PageResponse<>();
        holidayPageResponse.setPage(PageUtil.buildPageResponse(holidayPage));
        holidayPageResponse.setContent(holidays);
        return holidayPageResponse;

    }

    public Holiday getHolidayById(Long holidayId) {
        Optional<HolidayEntity> holidayEntity = holidayRepository.findById(holidayId);
        return holidayEntity.map(holidayMapper::toDto).orElse(null);
    }

    public Holiday getHolidayByDate(ZonedDateTime date){
        HolidayEntity holidayEntity = holidayRepository.findHolidayByDate(date);
        return holidayMapper.toDto(holidayEntity);
    }

    public Holiday createHoliday(Holiday holiday) {
        HolidayEntity holidayEntity = holidayMapper.toEntity(holiday);
        return holidayMapper.toDto(holidayRepository.save(holidayEntity));
    }

    public Holiday updateHoliday(Holiday holiday, Long holidayId) {
        if (holidayRepository.findById(holidayId).isPresent()) {
            HolidayEntity holidayEntity = holidayMapper.toEntity(holiday);
            return holidayMapper.toDto(holidayRepository.save(holidayEntity));
        }
        return null;
    }

    public void deleteHoliday(Long holidayId) {
        holidayRepository.deleteById(holidayId);
    }

}
