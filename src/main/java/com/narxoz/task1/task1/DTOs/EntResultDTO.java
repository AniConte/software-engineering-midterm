package com.narxoz.task1.task1.DTOs;

import java.time.LocalDate;

import lombok.Data;

@Data
public class EntResultDTO {
    private Long id;
    private LocalDate examDate;
    private Integer score;
    private Long userId;
    private Long subjectId;
}