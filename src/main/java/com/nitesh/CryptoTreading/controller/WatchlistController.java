package com.nitesh.CryptoTreading.controller;

import com.nitesh.CryptoTreading.modal.Coin;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.modal.Watchlist;
import com.nitesh.CryptoTreading.service.CoinService;
import com.nitesh.CryptoTreading.service.UserService;
import com.nitesh.CryptoTreading.service.WatchlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/watchlist")
public class WatchlistController {

    @Autowired
    private WatchlistService watchlistService;

    @Autowired
    private UserService userService;

    @Autowired
    private CoinService coinService;

    @GetMapping("/user")
    public ResponseEntity<Watchlist> getUserWatchlist(
            @RequestHeader("Authorization") String jwt
    ) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);
        Watchlist watchlist = watchlistService.findUserWatchList(user.getId());

        return ResponseEntity.ok(watchlist);
    }

    @GetMapping("/{watchListId}")
    public ResponseEntity<Watchlist> getWatchListById(
            @PathVariable Long watchListId
    ) throws Exception {

        Watchlist watchlist = watchlistService.findById(watchListId);
        return ResponseEntity.ok(watchlist);
    }

    @PatchMapping("/add/coin/{coinId}")
    public ResponseEntity<Watchlist> addToWatchList(
            @RequestHeader("Authorization") String jwt,
            @PathVariable String coinId
    ) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);
        Coin coin = coinService.findById(coinId);

        Watchlist updatedWatchlist =
                watchlistService.addItemToWatchlist(coin, user);

        return ResponseEntity.ok(updatedWatchlist);
    }
}
