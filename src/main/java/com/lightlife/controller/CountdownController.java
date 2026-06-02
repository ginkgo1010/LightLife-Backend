package com.lightlife.controller;

import com.lightlife.common.Result;
import com.lightlife.entity.Countdown;
import com.lightlife.service.CountdownService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/countdown")
public class CountdownController {

    @Autowired
    private CountdownService countdownService;

    @GetMapping("/list")
    public Result<List<Countdown>> getCountdownList(HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<Countdown> list = countdownService.getCountdownList(userId);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Void> addCountdown(@RequestBody Countdown countdown, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            countdownService.addCountdown(userId, countdown);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping
    public Result<Void> updateCountdown(@RequestBody Countdown countdown, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            countdownService.updateCountdown(userId, countdown);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteCountdown(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            countdownService.deleteCountdown(userId, id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}