package com.lightlife.controller;

import com.lightlife.common.Result;
import com.lightlife.entity.FoodRecord;
import com.lightlife.service.FoodRecordService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodRecordController {

    @Autowired
    private FoodRecordService foodRecordService;

    @GetMapping("/list")
    public Result<List<FoodRecord>> getFoodList(@RequestParam(required = false) String date,
                                                 HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<FoodRecord> list = foodRecordService.getFoodList(userId, date);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Void> addFoodRecord(@RequestBody FoodRecord record, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            foodRecordService.addFoodRecord(userId, record);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping
    public Result<Void> updateFoodRecord(@RequestBody FoodRecord record, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            foodRecordService.updateFoodRecord(userId, record);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteFoodRecord(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            foodRecordService.deleteFoodRecord(userId, id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}