package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.modal.Coin;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.Wallet;
import com.nitesh.CryptoTreading.modal.Watchlist;

public interface WatchlistService {
    Watchlist findUserWatchList(Long userId) throws Exception;
    Watchlist createWatchList(User user);
    Watchlist findById(Long id) throws Exception;
    Coin addItemToWatchlist(Coin coin,User user) throws Exception;

}
