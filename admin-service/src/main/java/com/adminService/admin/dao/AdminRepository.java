package com.adminService.admin.dao;

import com.adminService.admin.entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AdminRepository  extends JpaRepository<Admin, UUID> {
    boolean existsByEmail(String email);
}
