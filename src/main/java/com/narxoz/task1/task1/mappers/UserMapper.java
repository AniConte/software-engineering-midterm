package com.narxoz.task1.task1.mappers;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.narxoz.task1.task1.DTOs.UserDTO;
import com.narxoz.task1.task1.entities.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "name", target = "fullname")
    @Mapping(source = "username", target = "username")
    @Mapping(source = "password", target = "password")
    UserDTO toUserDTO(User user);

    @InheritInverseConfiguration
    @Mapping(target = "sex", ignore = true)
    @Mapping(target = "subjects", ignore = true)
    @Mapping(target = "permissions", ignore = true)
    User toUserEntity(UserDTO userDTO);
}