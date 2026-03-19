package com.example.CrudDemo01.controllers;

import com.example.CrudDemo01.dtos.LoginRequest;
import com.example.CrudDemo01.dtos.LoginResponse;
import com.example.CrudDemo01.entities.User;
import com.example.CrudDemo01.services.UserService;
import com.example.CrudDemo01.utils.JwtUtils;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class UserController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse>  login(@RequestBody LoginRequest loginRequest){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUserName(),
                        loginRequest.getPassword()
                )
        );
        String token = jwtUtils.generateToken(loginRequest.getUserName());
        return ResponseEntity.ok(new LoginResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User request){
        userService.register(request.getUserName(), request.getPassword(),request.getRole());
        return ResponseEntity.ok("User register successfully");
    }
}
