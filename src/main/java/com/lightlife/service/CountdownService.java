package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.entity.Countdown;

import java.util.List;

public interface CountdownService extends IService<Countdown> {
    List<Countdown> getCountdownList(Long userId);
    void addCountdown(Long userId, Countdown countdown);
    void updateCountdown(Long userId, Countdown countdown);
    void deleteCountdown(Long userId, Long countdownId);
}