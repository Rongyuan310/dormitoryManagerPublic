package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.springboot.entity.LostFound;

public interface LostFoundService extends IService<LostFound> {

    //新增失物招领记录
    int addLostFound(LostFound lostFound);

    //删除记录（仅允许删除已关闭的记录）
    int deleteLostFound(Integer id);

    //仅更新状态字段
    int updateStatusLostFound(Integer id, String status);

    //更新全字段
    int updateLostFound(LostFound lostFound);

    //分页查询（按物品名称模糊搜索）
    Page<LostFound> find(Integer pageNum, Integer pageSize, String search);
}
