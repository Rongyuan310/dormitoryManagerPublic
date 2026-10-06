package com.example.springboot.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.common.Result;
import com.example.springboot.entity.LostFound;
import com.example.springboot.service.LostFoundService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/lostFound")
public class LostFoundController {

    @Resource
    private LostFoundService lostFoundService;

    /**
     * 新增失物招领记录
     */
    @PostMapping("/add")
    public Result<?> add(@RequestBody LostFound lostFound) {
        int i = lostFoundService.addLostFound(lostFound);
        if (i == 1) {
            return Result.success();
        } else {
            return Result.error("-1", "添加失败");
        }
    }

    /**
     * 按ID删除（仅允许删除已关闭的记录）
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int i = lostFoundService.deleteLostFound(id);
        if (i == 1) {
            return Result.success();
        } else if (i == -2) {
            return Result.error("-1", "记录不存在");
        } else if (i == -1) {
            return Result.error("-1", "仅允许删除已关闭的记录");
        } else {
            return Result.error("-1", "删除失败");
        }
    }

    /**
     * 更新状态字段（请求体只传 status）
     */
    @PutMapping("/updateStatus/{id}")
    public Result<?> updateStatus(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        String status = body.get("status");
        int i = lostFoundService.updateStatusLostFound(id, status);
        if (i == -1) {
            return Result.error("-1", "无效的状态值");
        } else {
            return Result.success();
        }
    }

    /**
     * 更新全字段
     */
    @PutMapping("/update")
    public Result<?> update(@RequestBody LostFound lostFound) {
        int i = lostFoundService.updateLostFound(lostFound);
        if (i == -2) {
            return Result.error("-1", "记录不存在");
        } else if (i >= 0) {
            return Result.success();
        } else {
            return Result.error("-1", "更新失败");
        }
    }

    /**
     * 分页查询（按物品名称模糊搜索）
     */
    @GetMapping("/find")
    public Result<?> findPage(@RequestParam(defaultValue = "1") Integer pageNum,
                              @RequestParam(defaultValue = "10") Integer pageSize,
                              @RequestParam(defaultValue = "") String search) {
        Page<LostFound> page = lostFoundService.find(pageNum, pageSize, search);
        if (page != null) {
            return Result.success(page);
        } else {
            return Result.error("-1", "查询失败");
        }
    }
}
