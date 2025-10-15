// src/main/java/com/narxoz/task1/task1/services/EntSubjectService.java
package com.narxoz.task1.task1.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.narxoz.task1.task1.DTOs.EntSubjectDTO;
import com.narxoz.task1.task1.mappers.EntSubjectMapper;
import com.narxoz.task1.task1.repositories.EntSubject;
import com.narxoz.task1.task1.repositories.EntSubjectRepo;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EntSubjectService {
    private final EntSubjectRepo repo;
    private final EntSubjectMapper mapper;

    public List<EntSubjectDTO> getAll() {
        return repo.findAll().stream().map(mapper::toDTO).toList();
    }

    public EntSubjectDTO getById(Long id) {
        EntSubject e = repo.findById(id).orElseThrow(EntityNotFoundException::new);
        return mapper.toDTO(e);
    }

    public EntSubjectDTO create(EntSubjectDTO dto) {
        EntSubject e = mapper.toEntity(dto);
        e = repo.save(e);
        return mapper.toDTO(e);
    }

    public EntSubjectDTO update(Long id, EntSubjectDTO dto) {
        EntSubject e = repo.findById(id).orElseThrow(EntityNotFoundException::new);
        e.setName(dto.getName());
        e = repo.save(e);
        return mapper.toDTO(e);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}