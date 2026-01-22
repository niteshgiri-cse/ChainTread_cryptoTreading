package com.nitesh.CryptoTreading.repository;

import com.nitesh.CryptoTreading.modal.TwoFactorOTP;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TwoFactorOtpRepository extends JpaRepository<TwoFactorOTP, String> {

    // ✅ Correct method name (NO typo)
    TwoFactorOTP findByUser_Id(Long userId);
}
