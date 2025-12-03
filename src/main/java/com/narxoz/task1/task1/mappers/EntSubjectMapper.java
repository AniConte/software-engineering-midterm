package com.narxoz.task1.task1.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.narxoz.task1.task1.DTOs.EntSubjectDTO;
import com.narxoz.task1.task1.entities.EntSubject;

@Mapper(componentModel = "spring")
public interface EntSubjectMapper {
    EntSubjectDTO toDTO(EntSubject e);

    @Mapping(target = "users", ignore = true)
    EntSubject toEntity(EntSubjectDTO dto);

}