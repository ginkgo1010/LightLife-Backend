package com.lightlife.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.lightlife.common.Result;
import com.lightlife.entity.*;
import com.lightlife.service.*;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private BillService billService;

    @Autowired
    private WeightRecordService weightRecordService;

    @Autowired
    private FoodRecordService foodRecordService;

    @Autowired
    private TodoService todoService;

    @Autowired
    private DietPresetService dietPresetService;

    @Autowired
    private UserService userService;

    @GetMapping("/overview")
    public Result<Map<String, Object>> getOverview(HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            Map<String, Object> overview = new HashMap<>();

            LocalDate today = LocalDate.now();
            LocalDate firstDayOfMonth = LocalDate.of(today.getYear(), today.getMonth(), 1);

            // 账单统计
            List<Bill> monthBills = billService.getBillList(userId, firstDayOfMonth.toString(), today.toString());
            BigDecimal totalIncome = BigDecimal.ZERO;
            BigDecimal totalExpense = BigDecimal.ZERO;
            BigDecimal todayExpense = BigDecimal.ZERO;

            for (Bill bill : monthBills) {
                if (bill.getType() == 1) {
                    totalIncome = totalIncome.add(bill.getAmount());
                } else {
                    totalExpense = totalExpense.add(bill.getAmount());
                    if (bill.getDate().isEqual(today)) {
                        todayExpense = todayExpense.add(bill.getAmount());
                    }
                }
            }

            overview.put("todayExpense", todayExpense);
            overview.put("totalIncome", totalIncome);
            overview.put("totalExpense", totalExpense);
            overview.put("totalAsset", totalIncome.subtract(totalExpense));

            // 身体数据
            LambdaQueryWrapper<WeightRecord> weightWrapper = new LambdaQueryWrapper<>();
            weightWrapper.eq(WeightRecord::getUserId, userId)
                        .orderByDesc(WeightRecord::getDate)
                        .last("LIMIT 1");
            WeightRecord latestWeight = weightRecordService.getOne(weightWrapper);

            if (latestWeight != null) {
                overview.put("currentWeight", latestWeight.getWeight());
                overview.put("bmi", latestWeight.getBmi());
            }

            User user = userService.getById(userId);
            if (user != null) {
                overview.put("targetWeight", user.getTargetWeight());
            }

            // 今日摄入热量
            LambdaQueryWrapper<FoodRecord> foodWrapper = new LambdaQueryWrapper<>();
            foodWrapper.eq(FoodRecord::getUserId, userId)
                      .eq(FoodRecord::getDate, today);
            List<FoodRecord> todayFoods = foodRecordService.list(foodWrapper);
            int totalCalories = todayFoods.stream()
                .mapToInt(f -> f.getCalories() != null ? f.getCalories() : 0)
                .sum();
            overview.put("currentCalorie", totalCalories);
            overview.put("targetCalorie", 2500);

            // 待办统计
            LambdaQueryWrapper<Todo> todoWrapper = new LambdaQueryWrapper<>();
            todoWrapper.eq(Todo::getUserId, userId)
                      .eq(Todo::getIsCompleted, 0);
            long pendingTodos = todoService.count(todoWrapper);
            overview.put("pendingTodos", pendingTodos);

            // 饮食预设（最近3条）
            LambdaQueryWrapper<DietPreset> dietWrapper = new LambdaQueryWrapper<>();
            dietWrapper.eq(DietPreset::getUserId, userId)
                      .orderByDesc(DietPreset::getCreateTime)
                      .last("LIMIT 3");
            List<DietPreset> dietPresets = dietPresetService.list(dietWrapper);
            List<Map<String, Object>> dietPresetList = new ArrayList<>();
            for (DietPreset preset : dietPresets) {
                Map<String, Object> item = new HashMap<>();
                item.put("id", preset.getId());
                item.put("name", preset.getName());
                item.put("totalCalories", preset.getTotalCalories());
                dietPresetList.add(item);
            }
            overview.put("dietPresets", dietPresetList);

            // 今日日程
            LambdaQueryWrapper<Todo> todayTodoWrapper = new LambdaQueryWrapper<>();
            todayTodoWrapper.eq(Todo::getUserId, userId)
                           .ge(Todo::getDeadline, today.atStartOfDay())
                           .le(Todo::getDeadline, today.plusDays(1).atStartOfDay())
                           .orderByAsc(Todo::getDeadline);
            List<Todo> todayTodos = todoService.list(todayTodoWrapper);
            List<Map<String, Object>> todaySchedule = new ArrayList<>();
            for (Todo todo : todayTodos) {
                Map<String, Object> item = new HashMap<>();
                item.put("id", todo.getId());
                item.put("title", todo.getTitle());
                item.put("deadline", todo.getDeadline());
                item.put("isCompleted", todo.getIsCompleted());
                todaySchedule.add(item);
            }
            overview.put("todaySchedule", todaySchedule);

            return Result.success(overview);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
