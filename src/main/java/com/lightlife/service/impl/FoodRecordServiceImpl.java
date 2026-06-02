package com.lightlife.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lightlife.entity.FoodRecord;
import com.lightlife.mapper.FoodRecordMapper;
import com.lightlife.service.FoodRecordService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FoodRecordServiceImpl extends ServiceImpl<FoodRecordMapper, FoodRecord> implements FoodRecordService {

    @Override
    public List<FoodRecord> getFoodList(Long userId, String date) {
        LambdaQueryWrapper<FoodRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FoodRecord::getUserId, userId);

        if (date != null && !date.isEmpty()) {
            wrapper.eq(FoodRecord::getDate, LocalDate.parse(date));
        }

        wrapper.orderByAsc(FoodRecord::getMealType);

        return this.list(wrapper);
    }

    @Override
    public void addFoodRecord(Long userId, FoodRecord record) {
        record.setUserId(userId);
        this.save(record);
    }

    @Override
    public void updateFoodRecord(Long userId, FoodRecord record) {
        LambdaQueryWrapper<FoodRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FoodRecord::getId, record.getId())
               .eq(FoodRecord::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("记录不存在或无权限");
        }

        this.updateById(record);
    }

    @Override
    public void deleteFoodRecord(Long userId, Long recordId) {
        LambdaQueryWrapper<FoodRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FoodRecord::getId, recordId)
               .eq(FoodRecord::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("记录不存在或无权限");
        }

        this.removeById(recordId);
    }
}