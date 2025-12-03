package com.narxoz.task1.task1.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

import com.narxoz.task1.task1.DTOs.EntResultDTO;
import com.narxoz.task1.task1.entities.EntResult;

@Mapper(componentModel = "spring")
@Component
public interface EntResultMapper {
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "subject.id", target = "subjectId")
    EntResultDTO toDTO(EntResult e);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "subject", ignore = true)
    EntResult toEntity(EntResultDTO dto);
}