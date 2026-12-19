package com.example.loging_level_three.repository;

import com.example.loging_level_three.entity.register_entity;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface register_repository extends JpaRepository<register_entity, Integer> {

    Optional<register_entity>findByUsername(String username);
}
