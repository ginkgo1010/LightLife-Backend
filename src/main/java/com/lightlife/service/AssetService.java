package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.entity.Asset;

import java.util.List;

public interface AssetService extends IService<Asset> {
    List<Asset> getAssetList(Long userId);
    void addAsset(Long userId, Asset asset);
    void updateAsset(Long userId, Asset asset);
    void deleteAsset(Long userId, Long assetId);
}