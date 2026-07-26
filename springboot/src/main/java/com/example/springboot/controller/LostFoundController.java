package com.example.springboot.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.common.Result;
import com.example.springboot.entity.LostFound;
import com.example.springboot.service.LostFoundService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/lostFound")
public class LostFoundController {

    @Resource
    private LostFoundService lostFoundService;

    /**
     * 添加失物招领
     */
    @PostMapping("/add")
    public Result<?> add(@RequestBody LostFound lostFound) {

        int result = lostFoundService.addLostFound(lostFound);
        if (result == 1) {
            return Result.success();
        } else {
            return Result.error("-1", "查询失败");
        }
    }


    /**
     * 更新全字段失物招领
     */
    @PutMapping("/update")
    public Result<?> update(@RequestBody LostFound lostFound) {
        //更新调宿表信息
        int i = lostFoundService.updateLostFound(lostFound);
        if (i == 1) {
            return Result.success();
        } else {
            return Result.error("-1", "更新失败");
        }
    }

    /**
     * 更新状态字段
     */
    @PutMapping("/updateStatus/{id}")
    public Result<?> updateStatus(@PathVariable Integer id, @RequestBody LostFound lostFound) {
        int i = lostFoundService.updateStatusLostFound(id, lostFound.getStatus());
        if (i == 1) {
            return Result.success();
        } else {
            return Result.error("-1", "更新失败");
        }
    }

    /**
     * 删除订单
     */
    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Integer id) {
        int i = lostFoundService.deleteLostFound(id);
        if (i == 1) {
            return Result.success();
        } else {
            return Result.error("-1", "删除失败");
        }
    }

    /**
     * 查找订单
     */
    @GetMapping("/find")
    public Result<?> findPage(@RequestParam(defaultValue = "1") Integer pageNum,
                              @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<LostFound> page = lostFoundService.find(pageNum, pageSize);
        if (page != null) {
            return Result.success(page);
        } else {
            return Result.error("-1", "查询失败");
        }
    }
}
