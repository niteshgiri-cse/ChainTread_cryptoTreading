package com.nitesh.CryptoTreading.modal;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToOne
    private User user;

    @Column(nullable = false)
    private BigDecimal balance = BigDecimal.ZERO;
}
