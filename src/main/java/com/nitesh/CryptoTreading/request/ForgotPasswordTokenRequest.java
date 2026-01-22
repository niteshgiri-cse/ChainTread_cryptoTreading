package com.nitesh.CryptoTreading.request;

import com.nitesh.CryptoTreading.domain.VerificationType;
import lombok.Data;

@Data
public class ForgotPasswordTokenRequest {
private String sendTo;
private VerificationType verificationType;
}
