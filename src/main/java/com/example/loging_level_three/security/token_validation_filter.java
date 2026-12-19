package com.example.loging_level_three.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@AllArgsConstructor
public class token_validation_filter extends OncePerRequestFilter {

    private final jwt_utill utill_file;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterchain)
            throws SecurityException, IOException, ServletException {

        String header=request.getHeader("Authorization");

        if(header!=null && header.startsWith("Bearer ")){
            String token=header.substring(7);

            if(!utill_file.validation_token(token)){
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid JWT Token");
                return;
            }
            String usernme=utill_file.extract_username(token);
            String role=utill_file.extract_role(token);

            UsernamePasswordAuthenticationToken auth=new UsernamePasswordAuthenticationToken(usernme,null, List.of(new SimpleGrantedAuthority("ROLE_"+role)));

            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        filterchain.doFilter(request,response);
    }
}
