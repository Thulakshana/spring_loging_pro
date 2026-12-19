package com.example.loging_level_three.controller;

import com.example.loging_level_three.dto.request_dto.loging_request_dto;
import com.example.loging_level_three.dto.request_dto.register_request_dto;
import com.example.loging_level_three.dto.response_dto.loging_response_dto;
import com.example.loging_level_three.dto.response_dto.register_response_dto;
import com.example.loging_level_three.service.loging_service;
import com.example.loging_level_three.service.register_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class auth_controller {

    private final register_service reg_service;
    private final loging_service log_service;

    @PostMapping("/register")
    public ResponseEntity<register_response_dto>register_user(@RequestBody register_request_dto user_details){
        return reg_service.register_user(user_details);
    }

    @PostMapping("/loging")
    public ResponseEntity<loging_response_dto>loging_user(@RequestBody loging_request_dto pass_username){
        return ResponseEntity.ok(log_service.loging(pass_username));
    }



}
