package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.domain.VerificationType;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.VerificationCode;

public interface VerificationCodeService {
    public VerificationCode sendVerificationCode(User user , VerificationType verificationType);
    VerificationCode getVerificationCodeById(Long Id) throws Exception;
    VerificationCode getVerificationCodeByUser(Long userId);
      void deleteVerificationById(VerificationCode verificationCode);

}
