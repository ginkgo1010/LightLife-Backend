package com.lightlife.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lightlife.entity.DietPreset;
import com.lightlife.mapper.DietPresetMapper;
import com.lightlife.service.DietPresetService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DietPresetServiceImpl extends ServiceImpl<DietPresetMapper, DietPreset> implements DietPresetService {

    @Override
    public List<DietPreset> getPresetList(Long userId) {
        LambdaQueryWrapper<DietPreset> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DietPreset::getUserId, userId);
        wrapper.orderByDesc(DietPreset::getCreateTime);
        return this.list(wrapper);
    }

    @Override
    public void addPreset(Long userId, DietPreset preset) {
        preset.setUserId(userId);
        this.save(preset);
    }

    @Override
    public void updatePreset(Long userId, DietPreset preset) {
        LambdaQueryWrapper<DietPreset> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DietPreset::getId, preset.getId())
               .eq(DietPreset::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("预设不存在或无权限");
        }

        this.updateById(preset);
    }

    @Override
    public void deletePreset(Long userId, Long presetId) {
        LambdaQueryWrapper<DietPreset> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DietPreset::getId, presetId)
               .eq(DietPreset::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("预设不存在或无权限");
        }

        this.removeById(presetId);
    }
}