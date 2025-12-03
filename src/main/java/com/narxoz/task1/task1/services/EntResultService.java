package com.narxoz.task1.task1.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.narxoz.task1.task1.DTOs.EntResultDTO;
import com.narxoz.task1.task1.entities.EntResult;
import com.narxoz.task1.task1.entities.EntSubject;
import com.narxoz.task1.task1.entities.User;
import com.narxoz.task1.task1.mappers.EntResultMapper;
import com.narxoz.task1.task1.repositories.EntResultRepo;
import com.narxoz.task1.task1.repositories.EntSubjectRepo;
import com.narxoz.task1.task1.repositories.UserRepo;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EntResultService {
    private final EntResultRepo repo;
    private final UserRepo userRepo;
    private final EntSubjectRepo subjectRepo;
    private final EntResultMapper mapper;

    public List<EntResultDTO> getAll() {
        return repo.findAll().stream().map(mapper::toDTO).toList();
    }

    public EntResultDTO getById(Long id) {
        EntResult e = repo.findById(id).orElseThrow(EntityNotFoundException::new);
        return mapper.toDTO(e);
    }

    public EntResultDTO create(EntResultDTO dto) {
        User u = userRepo.findById(dto.getUserId()).orElseThrow(EntityNotFoundException::new);
        EntSubject s = subjectRepo.findById(dto.getSubjectId()).orElseThrow(EntityNotFoundException::new);
        EntResult e = mapper.toEntity(dto);
        e.setUser(u);
        e.setSubject(s);
        e = repo.save(e);
        return mapper.toDTO(e);
    }

    public EntResultDTO update(Long id, EntResultDTO dto) {
        EntResult e = repo.findById(id).orElseThrow(EntityNotFoundException::new);
        if (dto.getUserId() != null) {
            User u = userRepo.findById(dto.getUserId()).orElseThrow(EntityNotFoundException::new);
            e.setUser(u);
        }
        if (dto.getSubjectId() != null) {
            EntSubject s = subjectRepo.findById(dto.getSubjectId()).orElseThrow(EntityNotFoundException::new);
            e.setSubject(s);
        }
        if (dto.getExamDate() != null) {
            e.setExamDate(dto.getExamDate());
        }
        if (dto.getScore() != null) {
            e.setScore(dto.getScore());
        }
        e = repo.save(e);
        return mapper.toDTO(e);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}