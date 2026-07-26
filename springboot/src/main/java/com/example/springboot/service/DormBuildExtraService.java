package com.example.springboot.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.springboot.entity.DormRoom;

import java.util.List;


public interface DormBuildExtraService extends IService<DormRoom> {
    //查询查询宿舍楼所有房间
    Page<DormRoom> find(Integer pageNum, Integer pageSize, Integer dormBuildId);
}
