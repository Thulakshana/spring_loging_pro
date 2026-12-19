package com.example.loging_level_three.service;

import com.example.loging_level_three.dto.request_dto.register_request_dto;
import com.example.loging_level_three.dto.response_dto.register_response_dto;
import com.example.loging_level_three.entity.register_entity;
import com.example.loging_level_three.repository.register_repository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class register_service {

    private final register_repository reg_repo;
    private final PasswordEncoder pass_en;

    public ResponseEntity<register_response_dto>register_user(register_request_dto reg_user_details){

        register_entity reg_en=new register_entity();

        reg_en.setFull_name(reg_user_details.getFull_name());
        reg_en.setUser_role(reg_user_details.getUser_role());
        reg_en.setUsername(reg_user_details.getUsername());

        reg_en.setPassword(pass_en.encode(reg_user_details.getPassword()));



        register_entity saved=reg_repo.save(reg_en);

        //response dto ekata convert karanava

        register_response_dto response_dt=new register_response_dto();

        response_dt.setFull_name(saved.getFull_name());
        response_dt.setUser_role(saved.getUser_role());
        response_dt.setUsername(saved.getUsername());

        return ResponseEntity.status(201).body(response_dt);

    }
}
