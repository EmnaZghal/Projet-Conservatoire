package com.participateService.participate.dao;

import com.participateService.participate.entities.Participate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ParticipateRepository extends JpaRepository<Participate, UUID> {
}
