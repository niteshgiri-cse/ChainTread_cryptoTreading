package com.nitesh.CryptoTreading.repository;

import com.nitesh.CryptoTreading.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
}
