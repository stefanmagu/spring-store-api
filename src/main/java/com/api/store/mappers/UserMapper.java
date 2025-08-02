package com.api.store.mappers;

import com.api.store.dtos.RegisterUserRequest;
import com.api.store.dtos.UpdateUserRequest;
import com.api.store.dtos.UserDto;
import com.api.store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(RegisterUserRequest request);
    void updateEntity(UpdateUserRequest request, @MappingTarget User user);
}
