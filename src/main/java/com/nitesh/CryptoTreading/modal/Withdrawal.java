package com.nitesh.CryptoTreading.modal;

import com.nitesh.CryptoTreading.domain.WithdrawalStatus;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.sql.results.spi.LoadContexts;

import java.time.LocalDateTime;

@Data
@Entity
public class Withdrawal {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private WithdrawalStatus Status;
    private Long amount;
    @ManyToOne
    private User user;
    private LocalDateTime date=LocalDateTime.now();

}
