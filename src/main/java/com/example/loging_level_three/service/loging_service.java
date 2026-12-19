package com.example.loging_level_three.service;

import com.example.loging_level_three.dto.request_dto.loging_request_dto;
import com.example.loging_level_three.dto.response_dto.loging_response_dto;
import com.example.loging_level_three.entity.register_entity;
import com.example.loging_level_three.repository.register_repository;
import com.example.loging_level_three.security.jwt_utill;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@AllArgsConstructor
public class loging_service {

    private final register_repository reg_repo;
    private final PasswordEncoder pass_en;
    private final jwt_utill utill_file;

    public loging_response_dto loging(loging_request_dto user_details){

        register_entity registerd_user=reg_repo.findByUsername(user_details.getUsername()).
                orElseThrow(()->new RuntimeException("user not found"));

        if(!pass_en.matches(
                user_details.getPassword(),
                registerd_user.getPassword()
        )){
            throw new RuntimeException("invalid password");
        }

        String token =utill_file.genarate_token(
                registerd_user.getUsername(),
                registerd_user.getUser_role()
        );

        return new loging_response_dto(token,registerd_user.getUser_role());



    }
}
