package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.DormRoom;
import com.example.springboot.mapper.DormBuildExtraMapper;
import com.example.springboot.service.DormBuildExtraService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class DormBuildExtraServiceImpl
    extends ServiceImpl<DormBuildExtraMapper, DormRoom> implements DormBuildExtraService {

    @Resource
    private DormBuildExtraMapper dormBuildExtraMapper;


    @Override
    public Page<DormRoom> find(Integer pageNum, Integer pageSize, Integer dormBuildId) {
        Page<DormRoom> page = new Page<>(pageNum, pageSize);
        QueryWrapper<DormRoom> qw = new QueryWrapper<>();
        if (dormBuildId != null) {
            qw.eq("dormbuild_id", dormBuildId);
        }
        return dormBuildExtraMapper.selectPage(page, qw);
    }
    
}
