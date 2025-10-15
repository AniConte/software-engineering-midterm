// src/main/java/com/narxoz/task1/task1/repositories/UserRepo.java
package com.narxoz.task1.task1.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
}