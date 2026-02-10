package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.modal.Coin;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.Watchlist;
import com.nitesh.CryptoTreading.repository.WatchlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class WatchlistServiceImp implements WatchlistService {

    @Autowired
    private WatchlistRepository watchlistRepository;

    @Override
    public Watchlist findUserWatchList(Long userId) throws Exception {

        Watchlist watchlist = watchlistRepository.findByUserId(userId);

        if (watchlist == null) {
            throw new Exception("Watchlist not found");
        }

        return watchlist;
    }

    @Override
    public Watchlist createWatchList(User user) {

        Watchlist watchlist = new Watchlist();
        watchlist.setUser(user);

        return watchlistRepository.save(watchlist);
    }

    @Override
    public Watchlist findById(Long id) throws Exception {

        Optional<Watchlist> watchlistOptional = watchlistRepository.findById(id);

        if (watchlistOptional.isEmpty())
            throw new Exception("Watchlist not found");

        return watchlistOptional.get();
    }

    @Override
    public Watchlist addItemToWatchlist(Coin coin, User user) throws Exception {
        Watchlist watchlist = findUserWatchList(user.getId());
        boolean exists = watchlist.getCoins()
                .stream()
                .anyMatch(c -> c.getId().equals(coin.getId()));
        if (exists) {
            watchlist.getCoins()
                    .removeIf(c -> c.getId().equals(coin.getId()));
        } else {
            watchlist.getCoins().add(coin);
        }
        return watchlistRepository.save(watchlist);
    }

}
