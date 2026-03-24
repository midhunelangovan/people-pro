package com.peoplepro.authservice.Mapper;

import com.peoplepro.authservice.DataModel.User;
import com.peoplepro.authservice.EntityModel.UserEntity;
import com.peoplepro.authservice.Util.AuthUtils;
import org.mapstruct.AfterMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface UserMapper {

    @Mapping(target = "employee.id", source = "employeeId")
    @Mapping(target = "password", ignore = true)
    UserEntity toEntity(User user);

    @Mapping(target = "employeeId", source = "employee.id")
    User toDto(UserEntity userEntity);

    List<User> toDtoList(List<UserEntity> userEntity);

    List<UserEntity> toEntityList(List<User> user);

    @AfterMapping
    default void afterMappingToDto(@MappingTarget UserEntity userEntity, User user){
        userEntity.setPassword(AuthUtils.encryptPassword(user.getPassword()));
    }


}
