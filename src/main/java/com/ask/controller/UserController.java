package com.ask.controller;

import com.ask.model.User;
import com.ask.repository.UserRepository;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    UserRepository userRepository;

    @PostMapping(value = "/user")
    public User createUser(@RequestBody User user) throws Exception {
        if(userRepository.findByEmail(user.getEmail())!=null){
            throw new Exception("User already exists");
        }
        return userRepository.save(user);
    }

    @DeleteMapping(value = "/user/{id}")
    public void deleteUser(@PathVariable Long id) throws Exception {
        userRepository.deleteById(id);
    }
    @GetMapping(value = "/user")
    public List<User> deleteUser() throws Exception {
        return userRepository.findAll();
    }
    @GetMapping(value = "/user/{id}")
    public User getUser(@PathVariable Long id) throws Exception {
        return userRepository.findById(id).get();
    }
}
