package com.konsentrat.konsentrat.auth;

import org.springframework.data.jpa.repository.JpaRepository;
import com.konsentrat.konsentrat.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
