package com.nitesh.CryptoTreading.controller;

import com.nitesh.CryptoTreading.domain.WalletTransactionType;
import com.nitesh.CryptoTreading.modal.*;
import com.nitesh.CryptoTreading.repository.WalletTransactionRepository;
import com.nitesh.CryptoTreading.service.OrderService;
import com.nitesh.CryptoTreading.service.PaymentService;
import com.nitesh.CryptoTreading.service.UserService;
import com.nitesh.CryptoTreading.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
public class WalletController {

    @Autowired
    private WalletService walletService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @Autowired
    private WalletTransactionRepository walletTransactionRepository;

    @Autowired
    private PaymentService paymentService;



    @GetMapping("/api/wallet")
    public ResponseEntity<Wallet> getUserWallet(
            @RequestHeader("Authorization") String jwt) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);
        Wallet wallet = walletService.getUserWallet(user);

        return new ResponseEntity<>(wallet, HttpStatus.OK);
    }

    @PutMapping("/api/wallet/{walletId}/transfer")
    public ResponseEntity<Wallet> walletToWalletTransfer(
            @RequestHeader("Authorization") String jwt,
            @PathVariable Long walletId,
            @RequestBody WalletTransaction req) throws Exception {

        User senderUser = userService.findUserProfileByJwt(jwt);
        Wallet receiverWallet = walletService.findWalletById(walletId);

        Wallet senderWallet =
                walletService.walletToWalletTransfer(
                        senderUser,
                        receiverWallet,
                        req.getAmount()
                );
        String transferId = "TXN-" + System.currentTimeMillis();
        WalletTransaction senderTx = new WalletTransaction();
        senderTx.setWallet(senderWallet);
        senderTx.setAmount(req.getAmount());
        senderTx.setType(WalletTransactionType.TRANSFER_OUT);
        senderTx.setDate(LocalDate.now());
        senderTx.setPurpose("Wallet Transfer");
        senderTx.setTransferId(transferId);

        walletTransactionRepository.save(senderTx);

        WalletTransaction receiverTx = new WalletTransaction();
        receiverTx.setWallet(receiverWallet);
        receiverTx.setAmount(req.getAmount());
        receiverTx.setType(WalletTransactionType.TRANSFER_IN);
        receiverTx.setDate(LocalDate.now());
        receiverTx.setPurpose("Wallet Transfer");
        receiverTx.setTransferId(transferId);
        walletTransactionRepository.save(receiverTx);
        return new ResponseEntity<>(senderWallet, HttpStatus.OK);
    }

    @PutMapping("/api/wallet/order/{orderId}/pay")
    public ResponseEntity<Wallet> payOrderPayment(
            @RequestHeader("Authorization") String jwt,
            @PathVariable Long orderId) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);
        Order order = orderService.getOrderById(orderId);

        Wallet wallet = walletService.payOrderPayment(order, user);

        WalletTransaction tx = new WalletTransaction();
        tx.setWallet(wallet);
        tx.setAmount(order.getTotalPrice());
        tx.setType(WalletTransactionType.ORDER_PAYMENT);
        tx.setDate(LocalDate.now());
        tx.setPurpose("Order Payment");
        tx.setTransferId("ORDER-" + orderId);

        walletTransactionRepository.save(tx);

        return new ResponseEntity<>(wallet, HttpStatus.OK);
    }


    @PutMapping("/api/wallet/deposit")
    public ResponseEntity<Wallet> addBalanceToWallet(
            @RequestHeader("Authorization") String jwt,
            @RequestParam(name = "order_id") Long orderId,
            @RequestParam(name = "payment_id") String paymentId
    ) throws Exception {
        User user = userService.findUserProfileByJwt(jwt);
        Wallet wallet = walletService.getUserWallet(user);
        PaymentOrder order = paymentService.getPaymentOrderById(orderId);
        Boolean status = paymentService.processPaymentOrder(order, paymentId);

        if (status) {
            wallet = walletService.addBalance(wallet, order.getAmount());
            WalletTransaction transaction = new WalletTransaction();
            transaction.setWallet(wallet);
            transaction.setAmount(order.getAmount());
            transaction.setType(WalletTransactionType.DEPOSIT);
            transaction.setDate(LocalDate.now());
            transaction.setPurpose("Wallet Topup");
            transaction.setTransferId(paymentId);
            walletTransactionRepository.save(transaction);
        }
        return new ResponseEntity<>(wallet, HttpStatus.OK);
    }

    @PutMapping("/api/wallet/withdraw")
    public ResponseEntity<Wallet> withdrawAmount(
            @RequestHeader("Authorization") String jwt,
            @RequestParam Long amount) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);
        Wallet wallet = walletService.getUserWallet(user);
        wallet = walletService.withdraw(wallet, amount);

        WalletTransaction tx = new WalletTransaction();
        tx.setWallet(wallet);
        tx.setAmount(amount);
        tx.setType(WalletTransactionType.WITHDRAW);
        tx.setDate(LocalDate.now());
        tx.setPurpose("Wallet Withdraw");
        tx.setTransferId("WD-" + System.currentTimeMillis());

        walletTransactionRepository.save(tx);
        return new ResponseEntity<>(wallet, HttpStatus.OK);
    }

    @GetMapping("/api/wallet/transactions")
    public ResponseEntity<List<WalletTransaction>> getTransactions(
            @RequestHeader("Authorization") String jwt)
            throws Exception {

        User user = userService.findUserProfileByJwt(jwt);
        Wallet wallet = walletService.getUserWallet(user);

        List<WalletTransaction> transactions =
                walletTransactionRepository.findByWallet(wallet);

        return new ResponseEntity<>(transactions, HttpStatus.OK);
    }
}
