package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.domain.VerificationType;
import com.nitesh.CryptoTreading.modal.ForgotPasswordToken;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.VerificationCode;
import org.springframework.stereotype.Service;

@Service
public interface ForgetPasswordService {

    ForgotPasswordToken createToken(User user, String id, String otp,
                                    VerificationType verificationType,
                                    String sendTo);
    ForgotPasswordToken findById(String id);
    ForgotPasswordToken findByUserId(Long userId);
    void deleteToken(ForgotPasswordToken token);

}
