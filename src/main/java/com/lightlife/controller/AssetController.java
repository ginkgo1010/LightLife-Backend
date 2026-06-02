package com.lightlife.controller;

import com.lightlife.common.Result;
import com.lightlife.entity.Asset;
import com.lightlife.service.AssetService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/asset")
public class AssetController {

    @Autowired
    private AssetService assetService;

    @GetMapping("/list")
    public Result<List<Asset>> getAssetList(HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<Asset> list = assetService.getAssetList(userId);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Void> addAsset(@RequestBody Asset asset, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            assetService.addAsset(userId, asset);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping
    public Result<Void> updateAsset(@RequestBody Asset asset, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            assetService.updateAsset(userId, asset);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteAsset(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            assetService.deleteAsset(userId, id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

}