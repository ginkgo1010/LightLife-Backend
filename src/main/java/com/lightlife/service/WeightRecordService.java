package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.entity.WeightRecord;

import java.util.List;

public interface WeightRecordService extends IService<WeightRecord> {
    List<WeightRecord> getWeightList(Long userId, String startDate, String endDate);
    void addWeightRecord(Long userId, WeightRecord record);
    void updateWeightRecord(Long userId, WeightRecord record);
    void deleteWeightRecord(Long userId, Long recordId);
}