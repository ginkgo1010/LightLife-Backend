package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.entity.FoodRecord;

import java.util.List;

public interface FoodRecordService extends IService<FoodRecord> {
    List<FoodRecord> getFoodList(Long userId, String date);
    void addFoodRecord(Long userId, FoodRecord record);
    void updateFoodRecord(Long userId, FoodRecord record);
    void deleteFoodRecord(Long userId, Long recordId);
}