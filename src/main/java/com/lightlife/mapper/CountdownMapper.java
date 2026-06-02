package com.lightlife.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lightlife.entity.Countdown;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CountdownMapper extends BaseMapper<Countdown> {
}