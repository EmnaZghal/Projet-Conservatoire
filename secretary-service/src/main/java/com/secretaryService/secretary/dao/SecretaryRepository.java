package com.secretaryService.secretary.dao;

import com.secretaryService.secretary.entities.Secretary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SecretaryRepository extends JpaRepository<Secretary, UUID> {
    boolean existsByEmail(String email);
}
