package com.narxoz.task1.task1.mappers;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.narxoz.task1.task1.DTOs.EntSubjectDTO;
import com.narxoz.task1.task1.entities.EntSubject;

@SpringBootTest
@ActiveProfiles("test")
public class EntSubjectMapperTest {

    @Autowired
    private EntSubjectMapper mapper;

    @Test
    public void testToDTO() {
        EntSubject subject = new EntSubject();
        subject.setId(1L);
        subject.setName("Math");

        EntSubjectDTO dto = mapper.toDTO(subject);

        Assertions.assertEquals(Long.valueOf(1L), dto.getId());
        Assertions.assertEquals("Math", dto.getName());
    }

    @Test
    public void testToEntity() {
        EntSubjectDTO dto = new EntSubjectDTO();
        dto.setId(2L);
        dto.setName("Physics");

        EntSubject entity = mapper.toEntity(dto);

        Assertions.assertEquals(Long.valueOf(2L), entity.getId());
        Assertions.assertEquals("Physics", entity.getName());
    }
}