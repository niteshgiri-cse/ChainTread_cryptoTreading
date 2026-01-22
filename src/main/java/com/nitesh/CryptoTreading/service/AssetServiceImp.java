package com.nitesh.CryptoTreading.service;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.nitesh.CryptoTreading.modal.Asset;
import com.nitesh.CryptoTreading.modal.Coin;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetServiceImp implements AssetService {
        @Autowired
        private AssetRepository assetRepository;

    @Override
    public Asset createAsset(User user, Coin coin, double quantity) {
            Asset asset=new Asset();
            asset.setUser(user);
            asset.setCoin(coin);
            asset.setQuantity(quantity);
            asset.setBuyPrice(coin.getCurrentPrice());
            return assetRepository.save(asset);
    }

    @Override
    public Asset getAssetById(Long assetId) throws Exception {
        return assetRepository.findById(assetId).orElseThrow(()->
                new Exception("asset not found"));
    }

    @Override
    public Asset getAssetByIdAndId(Long userId, Long assetId) {
        return null;
    }

    @Override
    public List<Asset> getUsersAssets(Long userId) {
        return assetRepository.findByUserId(userId);
    }

    @Override
    public Asset updateAsset(Long assetId, double quantity) throws Exception {
        Asset oldAsset=getAssetById(assetId);
        oldAsset.setQuantity(quantity);
        return assetRepository.save(oldAsset);

    }

    @Override
    public Asset findAssetByUserIdAndCoinId(Long userId, String coinId) {
        return assetRepository.findByUserIdAndCoinId(userId,coinId);
    }

    @Override
    public void deleteAsset(Long assetId) {
        assetRepository.deleteById(assetId);
    }
}
