package com.nitesh.CryptoTreading.controller;

import com.nitesh.CryptoTreading.domain.PaymentMethod;
import com.nitesh.CryptoTreading.modal.PaymentOrder;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.response.PaymentResponse;
import com.nitesh.CryptoTreading.service.PaymentService;
import com.nitesh.CryptoTreading.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PaymentController {

    @Autowired
    private UserService userService;

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/payment/{paymentMethod}/amount/{amount}")
    public ResponseEntity<PaymentResponse> paymentHandler(
            @PathVariable PaymentMethod paymentMethod,
            @PathVariable Long amount,
            @RequestHeader("Authorization") String jwt
    ) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);

        PaymentOrder order = paymentService.createOrder(user, amount, paymentMethod);


        PaymentResponse paymentResponse;

        if (paymentMethod == PaymentMethod.RAZORPAY) {
            paymentResponse =
                    paymentService.createRazorpayPaymentLink(user, amount);
        }
        else {
            return ResponseEntity.badRequest().build();
        }

        return new ResponseEntity<>(paymentResponse, HttpStatus.CREATED);
    }
}
