package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.modal.Asset;
import com.nitesh.CryptoTreading.modal.Coin;
import com.nitesh.CryptoTreading.modal.User;

import java.util.List;

public interface AssetService {
    Asset createAsset(User user, Coin coin, double quantity);
    Asset getAssetById(Long assetId) throws Exception;
    Asset getAssetByIdAndId(Long userId,Long assetId);
    List<Asset>getUsersAssets(Long userId);
    Asset updateAsset(Long assetId, double quantity) throws Exception;
    Asset findAssetByUserIdAndCoinId(Long userId,String coinId);
    void deleteAsset(Long assetId);


}
