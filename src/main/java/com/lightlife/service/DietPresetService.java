package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.entity.DietPreset;

import java.util.List;

public interface DietPresetService extends IService<DietPreset> {
    List<DietPreset> getPresetList(Long userId);
    void addPreset(Long userId, DietPreset preset);
    void updatePreset(Long userId, DietPreset preset);
    void deletePreset(Long userId, Long presetId);
}