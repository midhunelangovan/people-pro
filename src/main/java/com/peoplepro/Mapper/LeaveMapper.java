package com.peoplepro.Mapper;

import com.peoplepro.DataModel.Leave;
import com.peoplepro.Entity.LeaveEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LeaveMapper {

    Leave toDto(LeaveEntity leaveEntity);

    @Mapping(target = "status", ignore = true)
    LeaveEntity toEntity(Leave leave);

    List<Leave> toDtoList(List<LeaveEntity> leaveEntityList);

    List<LeaveEntity> toEntityList(List<Leave> leaveList);
}
