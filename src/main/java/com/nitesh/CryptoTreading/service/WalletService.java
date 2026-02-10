package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.modal.Order;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.Wallet;

public interface WalletService {

    Wallet getUserWallet(User user);

    Wallet addBalance(Wallet wallet, Long money);

    Wallet findWalletById(Long id) throws Exception;

    Wallet walletToWalletTransfer(User sender, Wallet receiverWallet, Long amount) throws Exception;

    Wallet payOrderPayment(Order order, User user) throws Exception;

    Wallet withdraw(Wallet wallet, Long amount) throws Exception;

    void deductBalance(Wallet userWallet, Long amount);
}
