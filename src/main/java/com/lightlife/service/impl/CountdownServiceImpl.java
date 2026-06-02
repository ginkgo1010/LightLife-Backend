package com.lightlife.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lightlife.entity.Countdown;
import com.lightlife.mapper.CountdownMapper;
import com.lightlife.service.CountdownService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CountdownServiceImpl extends ServiceImpl<CountdownMapper, Countdown> implements CountdownService {

    @Override
    public List<Countdown> getCountdownList(Long userId) {
        LambdaQueryWrapper<Countdown> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Countdown::getUserId, userId);
        wrapper.orderByAsc(Countdown::getTargetDate);

        List<Countdown> list = this.list(wrapper);

        return list.stream()
                .sorted(Comparator.comparing(Countdown::getIsPinned).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public void addCountdown(Long userId, Countdown countdown) {
        countdown.setUserId(userId);
        if (countdown.getReminder() == null) {
            countdown.setReminder(0);
        }
        if (countdown.getIsPinned() == null) {
            countdown.setIsPinned(0);
        }
        this.save(countdown);
    }

    @Override
    public void updateCountdown(Long userId, Countdown countdown) {
        LambdaQueryWrapper<Countdown> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Countdown::getId, countdown.getId())
               .eq(Countdown::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("倒数日不存在或无权限");
        }

        this.updateById(countdown);
    }

    @Override
    public void deleteCountdown(Long userId, Long countdownId) {
        LambdaQueryWrapper<Countdown> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Countdown::getId, countdownId)
               .eq(Countdown::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("倒数日不存在或无权限");
        }

        this.removeById(countdownId);
    }
}