package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.modal.Coin;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CoinService {
    List<Coin> getCoinList(int page);
    String getMarketChart(String coinId, int days);
    String getCoinDetails(String coinId);
    Coin findById(String coinId) throws Exception;
    String  searchCoin(String keyword) throws Exception;
    String getTop50CoinsByMarketCapRank() throws Exception;
    String getTreadingCoins() throws Exception;





}
