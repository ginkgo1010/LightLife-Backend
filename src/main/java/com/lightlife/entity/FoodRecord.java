package com.lightlife.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("food_record")
public class FoodRecord {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private LocalDate date;

    private Integer mealType;

    private String foodName;

    private String portion;

    private Integer calories;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}