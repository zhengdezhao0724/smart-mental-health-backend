package com.mental.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mental.entity.Task;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TaskMapper extends BaseMapper<Task> {
}
