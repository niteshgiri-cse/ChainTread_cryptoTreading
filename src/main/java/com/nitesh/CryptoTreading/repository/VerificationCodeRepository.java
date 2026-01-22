package com.nitesh.CryptoTreading.repository;

import com.nitesh.CryptoTreading.modal.VerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VerificationCodeRepository extends JpaRepository<VerificationCode,Long> {
    public VerificationCode findByUserId(Long UserId);
}
