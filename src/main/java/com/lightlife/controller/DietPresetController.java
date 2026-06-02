package com.lightlife.controller;

import com.lightlife.common.Result;
import com.lightlife.entity.DietPreset;
import com.lightlife.service.DietPresetService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diet-preset")
public class DietPresetController {

    @Autowired
    private DietPresetService dietPresetService;

    @GetMapping("/list")
    public Result<List<DietPreset>> getPresetList(HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<DietPreset> list = dietPresetService.getPresetList(userId);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Void> addPreset(@RequestBody DietPreset preset, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            dietPresetService.addPreset(userId, preset);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping
    public Result<Void> updatePreset(@RequestBody DietPreset preset, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            dietPresetService.updatePreset(userId, preset);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deletePreset(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            dietPresetService.deletePreset(userId, id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}