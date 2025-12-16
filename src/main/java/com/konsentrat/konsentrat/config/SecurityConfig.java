package com.konsentrat.konsentrat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Para API (Postman / móvil) desactivamos CSRF por ahora
            .csrf(csrf -> csrf.disable())

            // Permitimos TODO temporalmente mientras construimos el MVP
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            )

            // Desactivamos el form login para que no redireccione
            .formLogin(form -> form.disable());

        return http.build();
    }
}
