package com.lightlife.controller;

import com.lightlife.common.Result;
import com.lightlife.entity.WeightRecord;
import com.lightlife.service.WeightRecordService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weight")
public class WeightRecordController {

    @Autowired
    private WeightRecordService weightRecordService;

    @GetMapping("/list")
    public Result<List<WeightRecord>> getWeightList(@RequestParam(required = false) String startDate,
                                                     @RequestParam(required = false) String endDate,
                                                     HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<WeightRecord> list = weightRecordService.getWeightList(userId, startDate, endDate);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/trend")
    public Result<List<WeightRecord>> getWeightTrend(@RequestParam(required = false) String startDate,
                                                      @RequestParam(required = false) String endDate,
                                                      HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<WeightRecord> list = weightRecordService.getWeightList(userId, startDate, endDate);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Void> addWeightRecord(@RequestBody WeightRecord record, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            weightRecordService.addWeightRecord(userId, record);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping
    public Result<Void> updateWeightRecord(@RequestBody WeightRecord record, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            weightRecordService.updateWeightRecord(userId, record);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteWeightRecord(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            weightRecordService.deleteWeightRecord(userId, id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}