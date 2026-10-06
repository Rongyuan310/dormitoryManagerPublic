package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.springboot.entity.Repair;

import java.util.List;


public interface RepairService extends IService<Repair> {

    //显示订单数量
    public int showOrderNum();

    //新增订单
    int addNewOrder(Repair repair);

    //查询
    Page find(Integer pageNum, Integer pageSize, String search);

    //查询
    Page individualFind(Integer pageNum, Integer pageSize, String search, String name);

    //更新订单信息
    int updateNewOrder(Repair repair);

    //删除订单
    int deleteOrder(Integer id);

    //批量新增
    int batchAdd(List<Repair> list);

    //批量更新状态
    int batchUpdateStatus(List<Integer> ids, String state);

    //按条件批量更新
    int updateByCondition(Integer dormbuildId, String oldState, String newState);

    //按ID列表批量删除
    int batchDelete(List<Integer> ids);

    //按状态清理
    int clearByStatus(String status);
}
