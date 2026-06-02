package com.lightlife.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("countdown")
public class Countdown {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String eventName;

    private LocalDate targetDate;

    private String repeatType;

    private Integer repeatInterval;

    private Integer reminder;

    private Integer isPinned;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}