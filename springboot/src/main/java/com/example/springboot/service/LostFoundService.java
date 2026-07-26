package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.springboot.entity.LostFound;

public interface LostFoundService extends IService<LostFound> {
    //新增维修记录
    int addLostFound(LostFound lostFound);
    int updateLostFound(LostFound lostFound);
    int updateStatusLostFound(Integer id, String status);
    //查询
    Page<LostFound> find(Integer pageNum, Integer pageSize);
    //删除订单
    int deleteLostFound(Integer id);
}
