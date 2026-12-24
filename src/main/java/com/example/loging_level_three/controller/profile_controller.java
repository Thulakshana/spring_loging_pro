package com.example.loging_level_three.controller;

import com.example.loging_level_three.dto.request_dto.update_profile_request_dto;
import com.example.loging_level_three.dto.response_dto.update_profile_response_dto;
import com.example.loging_level_three.service.profile_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.Authenticator;

@RestController
@RequestMapping("/profile")
@AllArgsConstructor
public class profile_controller {

    private final profile_service prof_serv;

    @PutMapping("/update")
    public ResponseEntity<update_profile_response_dto>update_profile(@RequestBody  update_profile_request_dto input_details){

        //get logged user's username from jwt token

        Authentication auth= SecurityContextHolder.getContext().getAuthentication();

        String username=auth.getName();

        //update profile
        return ResponseEntity.ok(prof_serv.update_profile(username,input_details));

    }
}
