package com.konsentrat.konsentrat.auth;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.konsentrat.konsentrat.entities.User;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(String fullName, String username, String rawPassword, String role) {

        // 1) Crear usuario
        User user = new User();
        user.setFullName(fullName);
        user.setUsername(username);
        user.setRole(role);

        // 2) Convertir password en hash (esto es lo importante)
        String hash = passwordEncoder.encode(rawPassword);
        user.setPasswordHash(hash);

        // 3) Guardar en BD
        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public boolean validateLogin(String username, String rawPassword) {
        User user = userRepository.findByUsername(username);
        if (user == null) return false;

        // Compara password "en texto" contra el hash almacenado
        return passwordEncoder.matches(rawPassword, user.getPasswordHash());
    }
}
