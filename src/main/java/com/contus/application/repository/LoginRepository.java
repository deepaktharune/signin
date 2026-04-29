package com.contus.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.contus.application.model.Login;

public interface LoginRepository extends JpaRepository<Login, Integer> {

    boolean existsByEmail(String email);
}
