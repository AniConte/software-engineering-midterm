package com.narxoz.task1.task1.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.narxoz.task1.task1.entities.EntSubject;

@Repository
public interface EntSubjectRepo extends JpaRepository<EntSubject, Long> {
}