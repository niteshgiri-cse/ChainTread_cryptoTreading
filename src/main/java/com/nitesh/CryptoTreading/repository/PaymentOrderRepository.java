package com.nitesh.CryptoTreading.repository;

import com.nitesh.CryptoTreading.modal.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentOrderRepository extends JpaRepository<PaymentOrder,Long> {

}
