package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.domain.VerificationType;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.VerificationCode;
import com.nitesh.CryptoTreading.repository.VerificationCodeRepository;
import com.nitesh.CryptoTreading.utils.OtpUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.Optional;

@Service
public class VerificationCodeServiceImp implements VerificationCodeService {

    @Autowired
    private VerificationCodeRepository verificationCodeRepository;

    @Override
    public VerificationCode sendVerificationCode(User user , VerificationType verificationType) {
        VerificationCode verificationCode1=new VerificationCode();
        verificationCode1.setOtp(OtpUtils.generateOTP());
        verificationCode1.setVerificationType(verificationType);
        verificationCode1.setUser(user);
        return verificationCodeRepository.save(verificationCode1);

    }

    @Override
    public VerificationCode getVerificationCodeById(Long Id) throws Exception {
        Optional<VerificationCode> verificationCode=verificationCodeRepository.findById(Id);
        if(verificationCode.isPresent()){
            return verificationCode.get();
        }
        throw new Exception("Verification code not found");

    }

    @Override
    public VerificationCode getVerificationCodeByUser(Long userId) {
        return verificationCodeRepository.findByUserId(userId);
    }

    @Override
    public void deleteVerificationById(VerificationCode verificationCode) {
    verificationCodeRepository.delete(verificationCode);
    }
}
