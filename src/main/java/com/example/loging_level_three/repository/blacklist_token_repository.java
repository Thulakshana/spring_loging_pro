package com.example.loging_level_three.repository;

import com.example.loging_level_three.entity.blacklist_token;
import org.springframework.data.jpa.repository.JpaRepository;

public interface blacklist_token_repository extends JpaRepository<blacklist_token,Integer> {
    boolean existsByToken(String token);
}
