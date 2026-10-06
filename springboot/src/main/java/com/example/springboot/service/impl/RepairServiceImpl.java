package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.Repair;
import com.example.springboot.mapper.RepairMapper;
import com.example.springboot.service.RepairService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


@Service
public class RepairServiceImpl extends ServiceImpl<RepairMapper, Repair> implements RepairService {

    /**
     * 注入DAO层对象
     */
    @Resource
    private RepairMapper repairMapper;

    /**
     * 添加订单
     */
    @Override
    public int addNewOrder(Repair repair) {
        int insert = repairMapper.insert(repair);
        return insert;
    }

    /**
     * 查找订单
     */
    @Override
    public Page find(Integer pageNum, Integer pageSize, String search) {
        Page page = new Page<>(pageNum, pageSize);
        QueryWrapper<Repair> qw = new QueryWrapper<>();
        qw.like("title", search);
        Page orderPage = repairMapper.selectPage(page, qw);
        return orderPage;
    }

    @Override
    public Page individualFind(Integer pageNum, Integer pageSize, String search, String name) {
        Page page = new Page<>(pageNum, pageSize);
        QueryWrapper<Repair> qw = new QueryWrapper<>();
        qw.like("title", search);
        qw.eq("repairer", name);
        Page orderPage = repairMapper.selectPage(page, qw);
        return orderPage;
    }

    /**
     * 更新订单
     */
    @Override
    public int updateNewOrder(Repair repair) {
        int i = repairMapper.updateById(repair);
        return i;
    }

    /**
     * 删除订单
     */
    @Override
    public int deleteOrder(Integer id) {
        int i = repairMapper.deleteById(id);
        return i;
    }

    /**
     * 首页顶部：报修统计
     */
    @Override
    public int showOrderNum() {
        QueryWrapper<Repair> qw = new QueryWrapper<>();
        int orderCount = Math.toIntExact(repairMapper.selectCount(qw));
        return orderCount;
    }

    /**
     * 批量新增：1~20条，超限返回 -1，空数据返回 -2
     */
    @Override
    public int batchAdd(List<Repair> list) {
        if (list == null || list.isEmpty()) {
            return -2;
        }
        if (list.size() > 20) {
            return -1;
        }
        this.saveBatch(list);
        return list.size();
    }

    /**
     * 批量更新状态：同时填充 order_finishtime
     */
    @Override
    public int batchUpdateStatus(List<Integer> ids, String state) {
        if (ids == null || ids.isEmpty()) {
            return 0;
        }
        UpdateWrapper<Repair> uw = new UpdateWrapper<>();
        uw.in("id", ids)
          .set("state", state)
          .set("order_finishtime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        return repairMapper.update(null, uw);
    }

    /**
     * 按条件批量更新状态
     */
    @Override
    public int updateByCondition(Integer dormbuildId, String oldState, String newState) {
        LambdaUpdateWrapper<Repair> uw = new LambdaUpdateWrapper<>();
        uw.eq(Repair::getDormBuildId, dormbuildId)
          .eq(Repair::getState, oldState)
          .set(Repair::getState, newState);
        return repairMapper.update(null, uw);
    }

    /**
     * 按ID列表批量删除
     */
    @Override
    public int batchDelete(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return 0;
        }
        boolean b = this.removeBatchByIds(ids);
        return b ? ids.size() : 0;
    }

    /**
     * 按状态清理
     */
    @Override
    public int clearByStatus(String status) {
        LambdaQueryWrapper<Repair> qw = new LambdaQueryWrapper<>();
        qw.eq(Repair::getState, status);
        return repairMapper.delete(qw);
    }
}
