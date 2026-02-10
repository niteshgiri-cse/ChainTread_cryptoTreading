package com.nitesh.CryptoTreading.service;
import com.nitesh.CryptoTreading.domain.OrderType;
import com.nitesh.CryptoTreading.modal.Order;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.Wallet;
import com.nitesh.CryptoTreading.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class WalletServiceImp implements WalletService {
    @Autowired
    private WalletRepository walletRepository;

    @Override
    public Wallet getUserWallet(User user) {
        Wallet wallet = walletRepository.findByUserId(user.getId());
        if (wallet == null) {
            wallet = new Wallet();
            wallet.setUser(user);
            wallet.setBalance(BigDecimal.ZERO);
            wallet = walletRepository.save(wallet);
        }
        return wallet;
    }

    @Override
    public Wallet addBalance(Wallet wallet, Long money) {
        validateAmount(money);
        BigDecimal balance = wallet.getBalance() != null ? wallet.getBalance() : BigDecimal.ZERO;
        wallet.setBalance(balance.add(BigDecimal.valueOf(money)));
        return walletRepository.save(wallet);
    }

    @Override
    public Wallet findWalletById(Long id) throws Exception {
        return walletRepository.findById(id).orElseThrow(() -> new Exception("Wallet not found"));
    }

    @Override
    public Wallet walletToWalletTransfer(User sender, Wallet receiverWallet, Long amount) throws Exception {
        validateAmount(amount);
        Wallet senderWallet = getUserWallet(sender);
        BigDecimal transferAmount = BigDecimal.valueOf(amount);
        if (senderWallet.getBalance().compareTo(transferAmount) < 0) {
            throw new Exception("Insufficient balance");
        }
        senderWallet.setBalance(senderWallet.getBalance().subtract(transferAmount));
        walletRepository.save(senderWallet);
        if (receiverWallet.getBalance() == null) {
            receiverWallet.setBalance(BigDecimal.ZERO);
        }
        receiverWallet.setBalance(receiverWallet.getBalance().add(transferAmount));
        walletRepository.save(receiverWallet);
        return senderWallet;
    }

    @Override
    public Wallet payOrderPayment(Order order, User user) throws Exception {
        Wallet wallet = getUserWallet(user);
        BigDecimal price = order.getPrice();
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid order price");
        }
        if (order.getOrderType().equals(OrderType.BUY)) {
            if (wallet.getBalance().compareTo(price) < 0) {
                throw new Exception("Insufficient funds");
            }
            wallet.setBalance(wallet.getBalance().subtract(price));
        } else {
            wallet.setBalance(wallet.getBalance().add(price));
        }
        return walletRepository.save(wallet);
    }

    @Override
    public Wallet withdraw(Wallet wallet, Long amount) throws Exception {
        validateAmount(amount);
        BigDecimal withdrawAmount = BigDecimal.valueOf(amount);
        if (wallet.getBalance().compareTo(withdrawAmount) < 0) {
            throw new Exception("Insufficient balance");
        }
        wallet.setBalance(wallet.getBalance().subtract(withdrawAmount));
        return walletRepository.save(wallet);
    }

    private void validateAmount(Long amount) {
        if (amount == null || amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
    }
    @Override
    public void deductBalance(Wallet wallet, Long money) {

        if (money == null || money <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        BigDecimal balance = wallet.getBalance() != null ? wallet.getBalance() : BigDecimal.ZERO;

        if (balance.compareTo(BigDecimal.valueOf(money)) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        wallet.setBalance(balance.subtract(BigDecimal.valueOf(money)));

        walletRepository.save(wallet);
    }

}
