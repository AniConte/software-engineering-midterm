package com.narxoz.task1.task1.services;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import com.narxoz.task1.task1.DTOs.EntSubjectDTO;

import jakarta.transaction.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class EntSubjectServiceTest {

    @Autowired
    private EntSubjectService service;

    @Test
    public void testCreateReadUpdateDelete() {
        EntSubjectDTO dto = new EntSubjectDTO();
        dto.setName("Biology");

        EntSubjectDTO created = service.create(dto);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals("Biology", created.getName());

        EntSubjectDTO found = service.getById(created.getId());
        Assertions.assertEquals(created.getId(), found.getId());
        Assertions.assertEquals("Biology", found.getName());

        List<EntSubjectDTO> all = service.getAll();
        boolean contains = all.stream().anyMatch(s -> s.getId().equals(created.getId()));
        Assertions.assertTrue(contains);

        EntSubjectDTO updateDto = new EntSubjectDTO();
        updateDto.setName("Advanced Biology");

        EntSubjectDTO updated = service.update(created.getId(), updateDto);
        Assertions.assertEquals("Advanced Biology", updated.getName());

        service.delete(created.getId());
        jakarta.persistence.EntityNotFoundException exception = Assertions.assertThrows(
                jakarta.persistence.EntityNotFoundException.class,
                () -> service.getById(created.getId()));
    }
}