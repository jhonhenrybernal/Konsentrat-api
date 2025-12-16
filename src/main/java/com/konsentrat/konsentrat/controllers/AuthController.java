package com.konsentrat.konsentrat.controllers;

import org.springframework.web.bind.annotation.*;

import com.konsentrat.konsentrat.auth.AuthService;
import com.konsentrat.konsentrat.dto.LoginRequest;
import com.konsentrat.konsentrat.dto.RegisterRequest;
import com.konsentrat.konsentrat.entities.User;
import com.konsentrat.konsentrat.auth.JwtService;
import com.konsentrat.konsentrat.dto.LoginResponse;



@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	private final AuthService authService;
	private final JwtService jwtService;
	
	public AuthController(AuthService authService, JwtService jwtService) {
	    this.authService = authService;
	    this.jwtService = jwtService;
	}

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return authService.registerUser(
                request.getFullName(),
                request.getUsername(),
                request.getPassword(),
                request.getRole()
        );
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        User user = authService.findByUsername(request.getUsername());
        if (user == null) {
            throw new RuntimeException("Usuario no existe");
        }

        boolean ok = authService.validateLogin(request.getUsername(), request.getPassword());
        if (!ok) {
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtService.generateToken(user);

        long expiresInSeconds = 60L * 60L;

        return new LoginResponse(token, expiresInSeconds, user.getRole(), user.getUsername());
    }


}
