package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.example.springboot.entity.LostFound;
import com.example.springboot.mapper.LostFoundMapper;
import com.example.springboot.service.LostFoundService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class LostFoundServiceImpl extends ServiceImpl<LostFoundMapper, LostFound> implements LostFoundService {

    @Resource
    private LostFoundMapper lostFoundMapper;

    @Override
    public Page<LostFound> find(Integer pageNum, Integer pageSize) {
        Page<LostFound> page = new Page<>(pageNum, pageSize);
        return lostFoundMapper.selectPage(page, null);
    }

    @Override
    public int deleteLostFound(Integer id) {
        return lostFoundMapper.deleteById(id);
    }

    @Override
    public int updateLostFound(LostFound lostFound) {
        return lostFoundMapper.updateById(lostFound);
    }
    @Override
    public int updateStatusLostFound(Integer id, String status) {
        // 校验：只允许 claimed 或 closed
        if (!"claimed".equals(status) && !"closed".equals(status)) {
            return -1;  // 无效状态值
        }
        // 只更新 status 一个字段
        UpdateWrapper<LostFound> wrapper = new UpdateWrapper<>();
        wrapper.eq("id", id).set("status", status);
        return lostFoundMapper.update(null, wrapper);
    }

    @Override
    public int addLostFound(LostFound lostFound) {
        return lostFoundMapper.insert(lostFound);
    }
}
