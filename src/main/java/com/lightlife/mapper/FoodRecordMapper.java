package com.lightlife.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lightlife.entity.FoodRecord;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FoodRecordMapper extends BaseMapper<FoodRecord> {
}