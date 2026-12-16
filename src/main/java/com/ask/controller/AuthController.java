package com.ask.controller;

import com.ask.config.Jwtprovider;
import com.ask.model.AuthResponse;
import com.ask.model.User;
import com.ask.repository.UserRepository;
import com.ask.services.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CustomUserDetailsService userDetailsService;
    @Autowired
    private Jwtprovider jwtprovider;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    AuthenticationManager authenticationManager;
    @PostMapping("/register")
    public AuthResponse createUser(@RequestBody User user) throws Exception {
        User exsUser = userRepository.findByEmail(user.getEmail());
        if(exsUser!=null){
            throw new Exception("Email Already Exists");
        }
        User newUser = new User();
        newUser.setEmail(user.getEmail());
        newUser.setName(user.getName());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(newUser);
//        Authentication authentication =  authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(user.getEmail(),user.getPassword()));
         AuthResponse authResponse = new AuthResponse();
//        if(authentication.isAuthenticated()){
            authResponse.setJwt(jwtprovider.generateJwtToken(savedUser.getEmail()));
            authResponse.setMessage("Success");
//        }
        return authResponse;
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) throws Exception {
        User exsUser = userRepository.findByEmail(user.getEmail());
        if(exsUser==null){
            throw new Exception("Invalid user name");
        }
        Authentication authentication =  authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getEmail(),user.getPassword()));
        AuthResponse authResponse = new AuthResponse();
           return jwtprovider.generateJwtToken(exsUser.getEmail());

    }
}
