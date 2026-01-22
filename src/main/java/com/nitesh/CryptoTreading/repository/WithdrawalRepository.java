package com.nitesh.CryptoTreading.repository;

import com.nitesh.CryptoTreading.modal.Withdrawal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WithdrawalRepository extends JpaRepository<Withdrawal,Long> {
List<Withdrawal> findByUserId(Long userId);

}
