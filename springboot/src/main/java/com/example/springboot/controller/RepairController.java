package com.example.springboot.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springboot.common.Result;
import com.example.springboot.entity.Repair;
import com.example.springboot.service.RepairService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/repair")
public class RepairController {

    @Resource
    private RepairService repairService;

    /**
     * 添加订单
     */
    @PostMapping("/add")
    public Result<?> add(@RequestBody Repair repair) {
        int i = repairService.addNewOrder(repair);
        if (i == 1) {
            return Result.success();
        } else {
            return Result.error("-1", "添加失败");
        }
    }

    /**
     * 更新订单
     */
    @PutMapping("/update")
    public Result<?> update(@RequestBody Repair repair) {
        int i = repairService.updateNewOrder(repair);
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
        int i = repairService.deleteOrder(id);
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
                              @RequestParam(defaultValue = "10") Integer pageSize,
                              @RequestParam(defaultValue = "") String search) {
        Page page = repairService.find(pageNum, pageSize, search);
        if (page != null) {
            return Result.success(page);
        } else {
            return Result.error("-1", "查询失败");
        }
    }

    /**
     * 个人申报报修 分页查询
     */
    @GetMapping("/find/{name}")
    public Result<?> individualFind(@RequestParam(defaultValue = "1") Integer pageNum,
                                    @RequestParam(defaultValue = "10") Integer pageSize,
                                    @RequestParam(defaultValue = "") String search,
                                    @PathVariable String name) {
        System.out.println(name);
        Page page = repairService.individualFind(pageNum, pageSize, search, name);
        if (page != null) {
            return Result.success(page);
        } else {
            return Result.error("-1", "查询失败");
        }
    }

    /**
     * 首页顶部：报修统计
     */
    @GetMapping("/orderNum")
    public Result<?> orderNum() {
        int num = repairService.showOrderNum();
        if (num >= 0) {
            return Result.success(num);
        } else {
            return Result.error("-1", "报修统计查询失败");
        }
    }

    /**
     * 批量新增（1~20条）
     */
    @PostMapping("/batchAdd")
    public Result<?> batchAdd(@RequestBody List<Repair> list) {
        int i = repairService.batchAdd(list);
        if (i == -2) {
            return Result.error("-1", "提交数据不能为空");
        } else if (i == -1) {
            return Result.error("-1", "单次最多新增20条");
        } else {
            return Result.success(i);
        }
    }

    /**
     * 批量更新状态
     */
    @SuppressWarnings("unchecked")
    @PutMapping("/batchUpdateStatus")
    public Result<?> batchUpdateStatus(@RequestBody Map<String, Object> body) {
        List<Integer> ids = (List<Integer>) body.get("ids");
        String state = (String) body.get("state");
        int i = repairService.batchUpdateStatus(ids, state);
        return Result.success(i);
    }

    /**
     * 按条件批量更新
     */
    @PutMapping("/updateByCondition")
    public Result<?> updateByCondition(@RequestBody Map<String, Object> body) {
        Integer dormbuildId = (Integer) body.get("dormbuildId");
        String oldState = (String) body.get("oldState");
        String newState = (String) body.get("newState");
        int i = repairService.updateByCondition(dormbuildId, oldState, newState);
        return Result.success(i);
    }

    /**
     * 按ID列表批量删除
     */
    @DeleteMapping("/batchDelete")
    public Result<?> batchDelete(@RequestBody List<Integer> ids) {
        int i = repairService.batchDelete(ids);
        return Result.success(i);
    }

    /**
     * 按状态清理
     */
    @DeleteMapping("/clearByStatus")
    public Result<?> clearByStatus(@RequestParam String status) {
        int i = repairService.clearByStatus(status);
        return Result.success(i);
    }
}
