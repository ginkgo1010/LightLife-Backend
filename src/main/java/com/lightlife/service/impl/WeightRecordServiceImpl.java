package com.lightlife.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lightlife.entity.User;
import com.lightlife.entity.WeightRecord;
import com.lightlife.mapper.WeightRecordMapper;
import com.lightlife.service.UserService;
import com.lightlife.service.WeightRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class WeightRecordServiceImpl extends ServiceImpl<WeightRecordMapper, WeightRecord> implements WeightRecordService {

    @Autowired
    private UserService userService;

    @Override
    public List<WeightRecord> getWeightList(Long userId, String startDate, String endDate) {
        LambdaQueryWrapper<WeightRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WeightRecord::getUserId, userId);

        if (startDate != null && !startDate.isEmpty()) {
            wrapper.ge(WeightRecord::getDate, LocalDate.parse(startDate));
        }
        if (endDate != null && !endDate.isEmpty()) {
            wrapper.le(WeightRecord::getDate, LocalDate.parse(endDate));
        }

        wrapper.orderByDesc(WeightRecord::getDate);

        return this.list(wrapper);
    }

    @Override
    public void addWeightRecord(Long userId, WeightRecord record) {
        record.setUserId(userId);
        
        if (record.getDate() == null) {
            record.setDate(LocalDate.now());
        }
        
        // 获取用户身高计算BMI
        User user = userService.getById(userId);
        if (user != null && user.getHeight() != null && record.getWeight() != null) {
            BigDecimal heightInMeters = user.getHeight().divide(new BigDecimal("100"), 4, BigDecimal.ROUND_HALF_UP);
            BigDecimal bmi = record.getWeight().divide(heightInMeters.pow(2), 1, BigDecimal.ROUND_HALF_UP);
            record.setBmi(bmi);
        }
        
        this.save(record);
    }

    @Override
    public void updateWeightRecord(Long userId, WeightRecord record) {
        LambdaQueryWrapper<WeightRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WeightRecord::getId, record.getId())
               .eq(WeightRecord::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("记录不存在或无权限");
        }

        // 如果更新了体重，重新计算BMI
        if (record.getWeight() != null) {
            User user = userService.getById(userId);
            if (user != null && user.getHeight() != null) {
                BigDecimal heightInMeters = user.getHeight().divide(new BigDecimal("100"), 4, BigDecimal.ROUND_HALF_UP);
                BigDecimal bmi = record.getWeight().divide(heightInMeters.pow(2), 1, BigDecimal.ROUND_HALF_UP);
                record.setBmi(bmi);
            }
        }

        this.updateById(record);
    }

    @Override
    public void deleteWeightRecord(Long userId, Long recordId) {
        LambdaQueryWrapper<WeightRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WeightRecord::getId, recordId)
               .eq(WeightRecord::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("记录不存在或无权限");
        }

        this.removeById(recordId);
    }
}