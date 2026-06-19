package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.AdjustRoom;
import com.example.springboot.mapper.AdjustRoomMapper;
import com.example.springboot.service.AdjustRoomService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class AdjustRoomServiceImpl extends ServiceImpl<AdjustRoomMapper, AdjustRoom> implements AdjustRoomService {

    @Resource
    private AdjustRoomMapper adjustRoomMapper;

    @Override
    public Page find(Integer pageNum, Integer pageSize, String search) {
        Page<AdjustRoom> page = new Page<>(pageNum, pageSize);
        QueryWrapper<AdjustRoom> qw = new QueryWrapper<>();
        if (search != null && !search.trim().isEmpty()) {
            qw.and(w -> w.like("name", search).or().like("username", search));
        }
        return adjustRoomMapper.selectPage(page, qw);
    }

    @Override
    public int deleteAdjustment(Integer id) {
        return adjustRoomMapper.deleteById(id);
    }

    @Override
    public int updateApply(AdjustRoom adjustRoom) {
        return adjustRoomMapper.updateById(adjustRoom);
    }

    @Override
    public int addApply(AdjustRoom adjustRoom) {
        return adjustRoomMapper.insert(adjustRoom);
    }
}
