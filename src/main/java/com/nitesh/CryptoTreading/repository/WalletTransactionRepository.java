package com.nitesh.CryptoTreading.repository;

import com.nitesh.CryptoTreading.modal.Wallet;
import com.nitesh.CryptoTreading.modal.WalletTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction,Long> {
    List<WalletTransaction> findByWallet(Wallet wallet);

}
