package com.example.loging_level_three.security;

import com.example.loging_level_three.repository.blacklist_token_repository;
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
    private final blacklist_token_repository black_repo;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterchain
    ) throws IOException, ServletException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            // Step 1: Check blacklist
            if (black_repo.existsByToken(token)) {

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Token has been revoked");
                return;
            }

            // Step 2: Validate JWT
            if (!utill_file.validation_token(token)) {

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid JWT Token");
                return;
            }

            // Step 3: Extract username and role
            String username = utill_file.extract_username(token);
            String role = utill_file.extract_role(token);

            // Step 4: Create authentication
            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(
                            username,
                            null,
                            List.of(new SimpleGrantedAuthority("ROLE_" + role))
                    );

            // Step 5: Store authentication
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        // Step 6: Continue filter chain
        filterchain.doFilter(request, response);
    }
}