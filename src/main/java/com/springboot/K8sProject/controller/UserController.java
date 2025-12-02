package com.springboot.K8sProject.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.K8sProject.entity.User;
import com.springboot.K8sProject.repository.UserRepository;


@RestController
public class UserController {
	
    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    

    @GetMapping("/getALL")
    public List<User> registerForm() {
    	return userRepository.findAll();
    }

    @PostMapping("/register")
    public String saveUser(@RequestBody User user) {
        userRepository.save(user);
        return "Registration Successful!";
    }
    
    
    @DeleteMapping("/delete")
    public String deleteUser() {
    	userRepository.deleteAll();
    	return "ALL Users Deleted";
    }

}
