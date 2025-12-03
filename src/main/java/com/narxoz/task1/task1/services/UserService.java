package com.narxoz.task1.task1.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.narxoz.task1.task1.DTOs.UserDTO;
import com.narxoz.task1.task1.entities.User;
import com.narxoz.task1.task1.mappers.UserMapper;
import com.narxoz.task1.task1.repositories.UserRepo;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final UserMapper userMapper;

    public List<UserDTO> getAllUserDTOs() {
        return userRepo.findAll().stream().map(userMapper::toUserDTO).toList();
    }

    public UserDTO getUserDTO(Long id) {
        User user = userRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        return userMapper.toUserDTO(user);
    }

    public UserDTO create(UserDTO dto) {
        User e = userMapper.toUserEntity(dto);
        e = userRepo.save(e);
        return userMapper.toUserDTO(e);
    }

    public UserDTO update(Long id, UserDTO dto) {
        User e = userRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        if (dto.getFullname() != null) {
            e.setName(dto.getFullname());
        }
        if (dto.getEmail() != null) {
            e.setEmail(dto.getEmail());
        }
        e = userRepo.save(e);
        return userMapper.toUserDTO(e);
    }

    public void delete(Long id) {
        userRepo.deleteById(id);
    }
}