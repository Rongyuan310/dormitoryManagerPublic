package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.springboot.entity.Check;
import com.example.springboot.entity.DormRoom;
import com.example.springboot.entity.Water;

public interface CheckService extends IService<Check> {


    //新增订单
    int addNewOrder(Check check);
    int updateNewOrder(Check check);
    int addNewOrderWithValidation(Check check);
    int updateNewOrderWithValidation(Check check);
    //查询
    Page find(Integer pageNum, Integer pageSize, String search, String date1, String date2, Integer dormRoomId);

    //查询
    Page individualFind(Integer pageNum, Integer pageSize, String search, String name);


    //删除订单
    int deleteOrder(Integer id);

    Page<Check> findByIdPage(Integer pageNum, Integer pageSize, Integer dormRoomId);

    //按日期范围删除
    int deleteByDateRange(String startDate, String endDate);

    //按日期范围分页查询
    Page<Check> findByRange(Integer pageNum, Integer pageSize, String startDate, String endDate);
}
