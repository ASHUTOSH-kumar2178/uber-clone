package com.uber.clone.rider_service.filter;


import java.awt.List;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        try {
            String token = extractToken(request);

            if (token != null && JwtUtils.validateToken(token)) {

                Claims claims = jwtUtils.getAllClaims(token);

                String userName = claims.getSubject();

                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userName,
                        null, extractAuthorities(claims));

                                    SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            // TODO: handle exception
        }

        filterChain.doFilter(request, response);

    }

    private Collection<? extends GrantedAuthority> extractAuthorities(Claims claims) {
        java.util.List<String> role = claims.get("role", java.util.List.class);
        String existRole = role.get(0);
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + existRole));
    }

    private String extractToken(HttpServletRequest request) {
        String token = request.getHeader("Authorization"); // <-- Fix typo here
        if (token != null && token.startsWith("Bearer")) {
            return token.substring(7);
        }
        return null;
    }

}

