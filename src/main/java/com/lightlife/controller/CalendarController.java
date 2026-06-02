package com.lightlife.controller;

import com.lightlife.common.Result;
import com.lightlife.entity.Countdown;
import com.lightlife.entity.Todo;
import com.lightlife.service.CountdownService;
import com.lightlife.service.TodoService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/calendar")
public class CalendarController {

    @Autowired
    private TodoService todoService;

    @Autowired
    private CountdownService countdownService;

    @GetMapping("/events")
    public Result<List<Map<String, Object>>> getCalendarEvents(@RequestParam(required = false) String startDate,
                                                                @RequestParam(required = false) String endDate,
                                                                HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");

            List<Map<String, Object>> events = new ArrayList<>();

            // 获取待办事项作为事件
            List<Todo> todos = todoService.getTodoList(userId);
            for (Todo todo : todos) {
                Map<String, Object> event = new HashMap<>();
                event.put("id", "todo_" + todo.getId());
                event.put("title", todo.getTitle());
                event.put("type", "todo");
                event.put("completed", todo.getIsCompleted() == 1);

                if (todo.getDeadline() != null) {
                    event.put("date", todo.getDeadline().toLocalDate().toString());
                    event.put("datetime", todo.getDeadline().toString());
                }

                events.add(event);
            }

            // 获取倒数日作为事件
            List<Countdown> countdowns = countdownService.getCountdownList(userId);
            for (Countdown countdown : countdowns) {
                Map<String, Object> event = new HashMap<>();
                event.put("id", "countdown_" + countdown.getId());
                event.put("title", countdown.getEventName());
                event.put("type", "countdown");
                event.put("date", countdown.getTargetDate().toString());

                long daysUntil = countdown.getTargetDate().toEpochDay() - LocalDate.now().toEpochDay();
                event.put("daysRemaining", daysUntil);

                events.add(event);
            }

            return Result.success(events);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}