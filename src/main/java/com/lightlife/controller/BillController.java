package com.lightlife.controller;

import com.lightlife.common.Result;
import com.lightlife.entity.Bill;
import com.lightlife.service.BillService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;

    @GetMapping("/list")
    public Result<List<Bill>> getBillList(@RequestParam(required = false) String startDate,
                                          @RequestParam(required = false) String endDate,
                                          HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<Bill> list = billService.getBillList(userId, startDate, endDate);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public Result<Map<String, Object>> getStatistics(@RequestParam(required = false) String startDate,
                                                      @RequestParam(required = false) String endDate,
                                                      HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            Map<String, Object> statistics = billService.getStatistics(userId, startDate, endDate);
            return Result.success(statistics);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/monthly")
    public Result<List<Map<String, Object>>> getMonthlyStatistics(@RequestParam Integer year,
                                                                   HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<Map<String, Object>> statistics = billService.getMonthlyStatistics(userId, year);
            return Result.success(statistics);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Void> addBill(@RequestBody Bill bill, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            billService.addBill(userId, bill);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping
    public Result<Void> updateBill(@RequestBody Bill bill, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            billService.updateBill(userId, bill);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteBill(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            billService.deleteBill(userId, id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}