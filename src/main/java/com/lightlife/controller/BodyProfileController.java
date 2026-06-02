package com.lightlife.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.lightlife.common.Result;
import com.lightlife.entity.User;
import com.lightlife.entity.WeightRecord;
import com.lightlife.service.UserService;
import com.lightlife.service.WeightRecordService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/body")
public class BodyProfileController {

    @Autowired
    private UserService userService;

    @Autowired
    private WeightRecordService weightRecordService;

    @GetMapping("/profile")
    public Result<Map<String, Object>> getBodyProfile(HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            User user = userService.getById(userId);
            
            if (user == null) {
                return Result.error("用户不存在");
            }

            // 获取最新的体重记录作为当前体重
            LambdaQueryWrapper<WeightRecord> weightWrapper = new LambdaQueryWrapper<>();
            weightWrapper.eq(WeightRecord::getUserId, userId)
                        .orderByDesc(WeightRecord::getDate)
                        .last("LIMIT 1");
            WeightRecord latestWeight = weightRecordService.getOne(weightWrapper);

            Map<String, Object> profile = new HashMap<>();
            profile.put("height", user.getHeight());
            profile.put("weight", latestWeight != null ? latestWeight.getWeight() : null);
            profile.put("targetWeight", user.getTargetWeight());
            profile.put("waist", user.getWaist());
            profile.put("hip", user.getHip());
            profile.put("thigh", user.getThigh());
            profile.put("arm", user.getArm());

            return Result.success(profile);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/profile/update")
    public Result<Void> updateBodyProfile(@RequestBody Map<String, Object> profile, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            User user = userService.getById(userId);
            
            if (user == null) {
                return Result.error("用户不存在");
            }

            if (profile.containsKey("height") && profile.get("height") != null) {
                user.setHeight(new java.math.BigDecimal(profile.get("height").toString()));
            }
            if (profile.containsKey("targetWeight") && profile.get("targetWeight") != null) {
                user.setTargetWeight(new java.math.BigDecimal(profile.get("targetWeight").toString()));
            }
            if (profile.containsKey("waist") && profile.get("waist") != null) {
                user.setWaist(new java.math.BigDecimal(profile.get("waist").toString()));
            }
            if (profile.containsKey("hip") && profile.get("hip") != null) {
                user.setHip(new java.math.BigDecimal(profile.get("hip").toString()));
            }
            if (profile.containsKey("thigh") && profile.get("thigh") != null) {
                user.setThigh(new java.math.BigDecimal(profile.get("thigh").toString()));
            }
            if (profile.containsKey("arm") && profile.get("arm") != null) {
                user.setArm(new java.math.BigDecimal(profile.get("arm").toString()));
            }

            userService.updateById(user);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
