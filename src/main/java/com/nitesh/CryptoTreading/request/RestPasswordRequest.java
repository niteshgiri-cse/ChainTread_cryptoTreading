package com.nitesh.CryptoTreading.request;

import lombok.Data;

@Data
public class RestPasswordRequest {
    private String otp;
    private String password;

}
