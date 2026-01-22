package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.Withdrawal;
import lombok.With;
import org.springframework.security.web.access.channel.RetryWithHttpEntryPoint;

import java.util.List;

public interface WithdrawalService {
    Withdrawal requestWithdrawal(Long amount, User user);
    Withdrawal procedWithWithdrawal(Long withdrawalId,boolean accept) throws Exception;
    List<Withdrawal> getUsersWithdrawalHistory(User user);
    List<Withdrawal> getAllWithdrawalRequest();
}
