package com.example.loging_level_three.controller;

import com.example.loging_level_three.service.logout_service;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/logout")
@AllArgsConstructor
public class log_out_controller {

    private final logout_service lg_out_service;

    @PostMapping("logged_out")
    public ResponseEntity<String> log_out_user(@RequestHeader("Authorization")String header){
        if(header==null || header.startsWith("Bearer ")){
            return ResponseEntity.badRequest().body("token not found");
        }
        String token =header.substring(7);

        lg_out_service.log_out(token);

        return ResponseEntity.ok("log out seccefully");
    }
}
