package com.manhattan.controller;

import com.manhattan.bean.User;
import com.manhattan.dto.AuthRequest;
import com.manhattan.dto.AuthResponse;
import com.manhattan.repo.UserRepository;
import com.manhattan.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private UserDetailsService userDetailsService;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthRequest authRequest) throws Exception {
        // 1. Authenticate the user with username and password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );

        // 2. If authentication is successful, load UserDetails
        final UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUsername());
        
        // 3. Generate the JWT token
        final String jwt = jwtUtil.generateToken(userDetails);
        
        // 4. Get the user's role to send back to the frontend
        User user = userRepository.findByUsername(authRequest.getUsername()).get();

        // 5. Return the token, role, and username in the response
        return ResponseEntity.ok(new AuthResponse(jwt, user.getRole(), user.getUsername()));
    }
    
 // --- ADD THIS REGISTRATION ENDPOINT ---
    @PostMapping("/register")
    public ResponseEntity<?> saveUser(@RequestBody User user) {
        // Encode the password before saving it to the database
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }
}