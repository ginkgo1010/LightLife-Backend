package com.lightlife.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("diet_preset")
public class DietPreset {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private String name;

    private String foods;

    private Integer totalCalories;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}