package com.nitesh.CryptoTreading.service;
import com.nitesh.CryptoTreading.domain.PaymentMethod;
import com.nitesh.CryptoTreading.domain.PaymentOrderStatus;
import com.nitesh.CryptoTreading.modal.PaymentOrder;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.repository.PaymentOrderRepository;
import com.nitesh.CryptoTreading.response.PaymentResponse;
import com.nitesh.CryptoTreading.service.PaymentService;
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
        PaymentOrder paymentOrder = new PaymentOrder();
        paymentOrder.setUser(user);
        paymentOrder.setAmount(amount);
        paymentOrder.setPaymentMethod(paymentMethod);
        paymentOrder.setStatus(PaymentOrderStatus.PENDING);
        return paymentOrderRepository.save(paymentOrder);
    }

    @Override
    public PaymentOrder getPaymentOrderById(Long id) throws Exception {
        return paymentOrderRepository.findById(id).orElseThrow(() -> new Exception("Payment order not found"));
    }

    @Override
    public Boolean processPaymentOrder(PaymentOrder paymentOrder, String paymentId) throws RazorpayException {
        if (paymentOrder.getStatus() == PaymentOrderStatus.SUCCESS) {
            return true;
        }
        RazorpayClient razorpay = new RazorpayClient(apiKey, apiSecretKey);
        Payment payment = razorpay.payments.fetch(paymentId);
        String status = payment.get("status");
        if ("captured".equals(status)) {
            paymentOrder.setStatus(PaymentOrderStatus.SUCCESS);
            paymentOrderRepository.save(paymentOrder);
            return true;
        }
        paymentOrder.setStatus(PaymentOrderStatus.FAILED);
        paymentOrderRepository.save(paymentOrder);
        return false;
    }

    @Override
    public PaymentResponse createRazorpayPaymentLink(User user, Long amount, PaymentOrder paymentOrder) {
        try {
            Long amountInPaise = amount * 100;
            RazorpayClient razorpay = new RazorpayClient(apiKey, apiSecretKey);
            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount", amountInPaise);
            paymentLinkRequest.put("currency", "INR");
            JSONObject customer = new JSONObject();
            customer.put("name", user.getUsername());
            customer.put("email", user.getEmail());
            paymentLinkRequest.put("customer", customer);
            paymentLinkRequest.put("reminder_enable", true);
            paymentLinkRequest.put("callback_url", "http://localhost:5173/wallet?order_id=" + paymentOrder.getId());
            paymentLinkRequest.put("callback_method", "get");
            PaymentLink payment = razorpay.paymentLink.create(paymentLinkRequest);
            PaymentResponse res = new PaymentResponse();
            res.setPayment_url(payment.get("short_url"));
            return res;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
