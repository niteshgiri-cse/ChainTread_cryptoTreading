package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.domain.PaymentMethod;
import com.nitesh.CryptoTreading.modal.PaymentOrder;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.response.PaymentResponse;
import com.razorpay.RazorpayException;

public interface PaymentService {
    PaymentOrder createOrder(User user, Long amount, PaymentMethod paymentMethod);
    PaymentOrder getPaymentOrderById(Long id) throws Exception;
    Boolean processPaymentOrder(PaymentOrder paymentOrder, String paymentId) throws RazorpayException;
    PaymentResponse createRazorpayPaymentLink(User user, Long amount);



//    PaymentResponse createStripePaymentLink(User user, Long amount, Long orderId) throws StripeException;
//    PaymentResponse createStripePaymentLink(User user, Long amount,Long orderId) throws StripeException;

}
