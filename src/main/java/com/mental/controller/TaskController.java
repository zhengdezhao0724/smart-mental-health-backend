package com.mental.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mental.common.Result;
import com.mental.entity.Task;
import com.mental.mapper.TaskMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/task")
public class TaskController {

    @Autowired
    private TaskMapper taskMapper;

    @GetMapping("/list")
    public Result<IPage<Task>> getList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String taskLevel,
            @RequestParam(required = false) String schoolYear,
            @RequestParam(required = false) String semester,
            @RequestParam(required = false) String name) {
        Page<Task> pageParam = new Page<>(page, size);
        QueryWrapper<Task> wrapper = new QueryWrapper<>();

        if (taskLevel != null && !taskLevel.isEmpty()) {
            wrapper.eq("task_level", taskLevel);
        }
        if (schoolYear != null && !schoolYear.isEmpty()) {
            wrapper.eq("school_year", schoolYear);
        }
        if (semester != null && !semester.isEmpty()) {
            wrapper.eq("semester", semester);
        }
        if (name != null && !name.isEmpty()) {
            wrapper.like("task_name", name);
        }

        wrapper.orderByDesc("created_at");
        IPage<Task> result = taskMapper.selectPage(pageParam, wrapper);
        return Result.success(result);
    }

    @PostMapping("/create")
    public Result<Task> create(@RequestBody Task task) {
        taskMapper.insert(task);
        return Result.success(task);
    }

    @PutMapping("/update")
    public Result<Task> update(@RequestBody Task task) {
        taskMapper.updateById(task);
        return Result.success(task);
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        taskMapper.deleteById(id);
        return Result.success(null);
    }

    @GetMapping("/{id}")
    public Result<Task> getById(@PathVariable Long id) {
        Task task = taskMapper.selectById(id);
        return Result.success(task);
    }
}
