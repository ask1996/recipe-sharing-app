package com.ask.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class JWTFilter extends OncePerRequestFilter {
    @Autowired
    Jwtprovider jwtprovider;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
       String jwt =  request.getHeader("Authorization");
       if(jwt!=null && jwt.startsWith("Bearer ")){
           jwt= jwt.substring(7);
           String Username = jwtprovider.extractUserName(jwt);
           Authentication auth = new UsernamePasswordAuthenticationToken(Username, null, null);
           SecurityContextHolder.getContext().setAuthentication(auth);
       }
        filterChain.doFilter(request, response);
    }
}
