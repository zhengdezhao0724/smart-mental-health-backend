package com.mental.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("task")
public class Task {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long inventoryId;
    private String taskName;
    private String taskStatus;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String targetStudents;
    private String schoolYear;
    private String semester;
    private String taskLevel;
    private String description;
    private Long creatorId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
