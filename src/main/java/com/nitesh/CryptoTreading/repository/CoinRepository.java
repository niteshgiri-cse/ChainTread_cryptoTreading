package com.nitesh.CryptoTreading.repository;

import com.nitesh.CryptoTreading.modal.Coin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoinRepository extends JpaRepository<Coin,String> {



}
