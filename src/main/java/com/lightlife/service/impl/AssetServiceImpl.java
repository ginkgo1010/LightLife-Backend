package com.lightlife.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lightlife.entity.Asset;
import com.lightlife.mapper.AssetMapper;
import com.lightlife.service.AssetService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetServiceImpl extends ServiceImpl<AssetMapper, Asset> implements AssetService {

    @Override
    public List<Asset> getAssetList(Long userId) {
        LambdaQueryWrapper<Asset> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Asset::getUserId, userId);
        wrapper.orderByAsc(Asset::getId);
        return this.list(wrapper);
    }

    @Override
    public void addAsset(Long userId, Asset asset) {
        asset.setUserId(userId);
        this.save(asset);
    }

    @Override
    public void updateAsset(Long userId, Asset asset) {
        LambdaQueryWrapper<Asset> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Asset::getId, asset.getId())
               .eq(Asset::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("资产不存在或无权限");
        }

        this.updateById(asset);
    }

    @Override
    public void deleteAsset(Long userId, Long assetId) {
        LambdaQueryWrapper<Asset> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Asset::getId, assetId)
               .eq(Asset::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("资产不存在或无权限");
        }

        this.removeById(assetId);
    }
}