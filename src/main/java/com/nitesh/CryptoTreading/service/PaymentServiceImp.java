package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.domain.PaymentMethod;
import com.nitesh.CryptoTreading.domain.PaymentOrderStatus;
import com.nitesh.CryptoTreading.modal.PaymentOrder;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.repository.PaymentOrderRepository;
import com.nitesh.CryptoTreading.response.PaymentResponse;
import com.razorpay.Payment;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImp implements PaymentService {
    @Autowired
    private PaymentOrderRepository paymentOrderRepository;

    @Value("${razorpay.key_id}")
    private String apiKey;

    @Value("${razorpay.key_secret}")
    private String apiSecretKey;
    @Override
    public PaymentOrder createOrder(User user, Long amount, PaymentMethod paymentMethod) {
        PaymentOrder paymentOrder=new PaymentOrder();
        paymentOrder.setUser(user);
        paymentOrder.setAmount(amount);
        paymentOrder.setPaymentMethod(paymentMethod);
        return paymentOrderRepository.save(paymentOrder);
    }

    @Override
    public PaymentOrder getPaymentOrderById(Long id) throws Exception {
        return paymentOrderRepository.findById(id).orElseThrow(()->new Exception("payment order not found"));
    }

    @Override
    public Boolean processPaymentOrder(PaymentOrder paymentOrder, String paymentId) throws RazorpayException {
        if(paymentOrder.getStatus().equals(PaymentOrderStatus.PENDING)){
            if(paymentOrder.getPaymentMethod().equals(PaymentMethod.RAZORPAY)){
                RazorpayClient razorpay=new RazorpayClient(apiKey,apiSecretKey);
                Payment payment=razorpay.payments.fetch(paymentId);
                Integer amount =payment.get("amount");
                String status=payment.get("status");
                if(status.equals("capture")){
                    paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
                    return true;
                }
                paymentOrder.setStatus(PaymentOrderStatus.FAILED);
                paymentOrderRepository.save(paymentOrder);
                return false;
            }
            paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
            paymentOrderRepository.save(paymentOrder);
            return true;
        }
        return false;

    }

    @Override
    public PaymentResponse createRazorpayPaymentLink(User user, Long amount) {
        Long Amount=amount*100;
        try{
            RazorpayClient razorpay=new RazorpayClient(apiKey,apiSecretKey);
            JSONObject paymentLinkRequest=new JSONObject();
            paymentLinkRequest.put("amount",amount);
            paymentLinkRequest.put("currency","INR");
            JSONObject customer=new JSONObject();
            customer.put("name",user.getUsername());
            customer.put("email",user.getEmail());
            paymentLinkRequest.put("customer",customer);

            JSONObject notify=new JSONObject();
            notify.put("email",true);
            paymentLinkRequest.put("notify",notify);

            paymentLinkRequest.put("reminder_enable",true);
            paymentLinkRequest.put("call_back_url","http://localhost:5173/wallet");
            paymentLinkRequest.put("callback_method","get");

            PaymentLink payment=razorpay.paymentLink.create(paymentLinkRequest);
            String paymentLinkId=payment.get("id");
            String paymentLinkUrl=payment.get("short_url");

            PaymentResponse res=new PaymentResponse();
            res.setPayment_url(paymentLinkUrl);
            return res;

        } catch (RazorpayException e) {
            System.out.println("Error creating payment link:"+e.getMessage());
            throw new RuntimeException(e);
        }

    }



//    @Override
//    public PaymentResponse createStripePaymentLink(User user, Long amount, Long orderId) throws StripeException {
//        Stripe.apiKey = stripeSecretKey;
//
//        SessionCreateParams params =
//                SessionCreateParams.builder()
//                        .setMode(SessionCreateParams.Mode.PAYMENT)
//                        .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
//                        .setCustomerEmail(user.getEmail())
//                        .setSuccessUrl(
//                                "http://localhost:5173/wallet?order_id=" + orderId +
//                                        "&session_id={CHECKOUT_SESSION_ID}"
//                        )
//                        .setCancelUrl("http://localhost:5173/payment/cancel")
//                        .putMetadata("orderId", orderId.toString())
//                        .putMetadata("userId", user.getId().toString())
//                        .addLineItem(
//                                SessionCreateParams.LineItem.builder()
//                                        .setQuantity(1L)
//                                        .setPriceData(
//                                                SessionCreateParams.LineItem.PriceData.builder()
//                                                        .setCurrency("usd")
//                                                        .setUnitAmount(Math.multiplyExact(amount, 100))
//                                                        .setProductData(
//                                                                SessionCreateParams.LineItem
//                                                                        .PriceData
//                                                                        .ProductData
//                                                                        .builder()
//                                                                        .setName("Top up wallet")
//                                                                        .build()
//                                                        )
//                                                        .build()
//                                        )
//                                        .build()
//                        )
//                        .build();
//
//        Session session = Session.create(params);
//
//        PaymentResponse res = new PaymentResponse();
//        res.setPayment_url(session.getUrl());
//        return res;
//    }

}
