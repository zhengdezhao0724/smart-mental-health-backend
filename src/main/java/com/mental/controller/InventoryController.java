package com.mental.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mental.common.Result;
import com.mental.entity.Inventory;
import com.mental.mapper.InventoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryMapper inventoryMapper;

    @GetMapping("/recommended")
    public Result<List<Inventory>> getRecommended() {
        QueryWrapper<Inventory> wrapper = new QueryWrapper<>();
        wrapper.eq("is_recommended", true)
               .orderByDesc("created_at")
               .last("LIMIT 3");
        List<Inventory> list = inventoryMapper.selectList(wrapper);
        return Result.success(list);
    }

    @GetMapping("/list")
    public Result<IPage<Inventory>> getList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String schoolStage,
            @RequestParam(required = false) String module,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String name) {
        Page<Inventory> pageParam = new Page<>(page, size);
        QueryWrapper<Inventory> wrapper = new QueryWrapper<>();

        if (schoolStage != null && !schoolStage.isEmpty()) {
            wrapper.eq("school_stage", schoolStage);
        }
        if (module != null && !module.isEmpty()) {
            wrapper.eq("module", module);
        }
        if (type != null && !type.isEmpty()) {
            wrapper.eq("type", type);
        }
        if (name != null && !name.isEmpty()) {
            wrapper.like("name", name);
        }

        wrapper.orderByDesc("created_at");
        IPage<Inventory> result = inventoryMapper.selectPage(pageParam, wrapper);
        return Result.success(result);
    }

    @GetMapping("/count")
    public Result<Long> getCount() {
        Long count = inventoryMapper.selectCount(null);
        return Result.success(count);
    }
}
