package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.modal.PaymentDetails;
import com.nitesh.CryptoTreading.modal.User;

public interface PaymentDetailsServices {
    public PaymentDetails addPaymentDetails(String accountNumber,
        String accountHolderName,
        String ifsc,
        String bankName,
        User user
    );
    public PaymentDetails getUsersPaymentDetails(User user);

}

