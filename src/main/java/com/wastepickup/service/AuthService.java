package com.wastepickup.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wastepickup.dto.LoginRequest;
import com.wastepickup.dto.LoginResponse;
import com.wastepickup.dto.RegisterRequest;
import com.wastepickup.model.Role;
import com.wastepickup.model.User;
import com.wastepickup.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private  UserRepository userRepository ;
    private  PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
    		PasswordEncoder passwordEncoder) {
    		this.userRepository = userRepository;
    		this.passwordEncoder = passwordEncoder;
    		}
    public User register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // ✅ ENUM-safe
        user.setRole(request.getRole());

        user.setArea(request.getArea());

        return userRepository.save(user);
    }
    public LoginResponse login(LoginRequest request) {


    	User user = userRepository.findByEmail(request.getEmail())
    	.orElseThrow(() ->
    	new RuntimeException("Invalid credentials"));


    	if (!passwordEncoder.matches(
    	request.getPassword(),
    	user.getPassword())) {
    	throw new RuntimeException("Invalid credentials");
    	}


    	return new LoginResponse(user.getRole().name());
    	}
}
