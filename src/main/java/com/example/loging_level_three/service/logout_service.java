package com.example.loging_level_three.service;

import com.example.loging_level_three.entity.blacklist_token;
import com.example.loging_level_three.repository.blacklist_token_repository;
import com.example.loging_level_three.security.jwt_utill;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class logout_service {
    private final blacklist_token_repository black_repo;
    private final jwt_utill utill_file;

    public void log_out(String token){

        //validate token
        if(!utill_file.validation_token(token)){
            throw new RuntimeException("invalid token");
        }

        //add token to blacklist
        blacklist_token revoked=new blacklist_token();

        revoked.setToken(token);

        black_repo.save(revoked);

    }

}
