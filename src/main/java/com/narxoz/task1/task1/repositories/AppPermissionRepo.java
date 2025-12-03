package com.narxoz.task1.task1.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppPermissionRepo extends JpaRepository<AppPermission, Long> {
    Optional<AppPermission> findByName(String name);
}