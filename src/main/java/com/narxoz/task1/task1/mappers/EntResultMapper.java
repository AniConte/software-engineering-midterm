package com.narxoz.task1.task1.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.narxoz.task1.task1.DTOs.EntResultDTO;
import com.narxoz.task1.task1.repositories.EntResult;

@Mapper(componentModel = "spring")
public interface EntResultMapper {
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "subject.id", target = "subjectId")
    EntResultDTO toDTO(EntResult e);

    @Mapping(source = "userId", target = "user.id")
    @Mapping(source = "subjectId", target = "subject.id")
    EntResult toEntity(EntResultDTO dto);
}