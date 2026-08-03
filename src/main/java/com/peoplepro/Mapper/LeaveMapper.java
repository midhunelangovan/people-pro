package com.peoplepro.Mapper;

import com.peoplepro.DataModel.Leave;
import com.peoplepro.Entity.LeaveEntity;
import kals.com.core.mapper.BaseMapper;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface LeaveMapper extends BaseMapper<LeaveEntity, Leave> {
}
