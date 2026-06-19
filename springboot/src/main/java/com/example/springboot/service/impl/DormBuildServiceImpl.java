package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.DormBuild;
import com.example.springboot.mapper.DormBuildMapper;
import com.example.springboot.service.DormBuildService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class DormBuildServiceImpl extends ServiceImpl<DormBuildMapper, DormBuild> implements DormBuildService {

    @Resource
    private DormBuildMapper dormBuildMapper;

    @Override
    public int addNewBuilding(DormBuild dormBuild) {
        return dormBuildMapper.insert(dormBuild);
    }

    @Override
    public Page find(Integer pageNum, Integer pageSize, String search) {
        Page<DormBuild> page = new Page<>(pageNum, pageSize);
        QueryWrapper<DormBuild> qw = new QueryWrapper<>();
        if (search != null && !search.trim().isEmpty()) {
            qw.like("dormbuild_name", search);
        }
        return dormBuildMapper.selectPage(page, qw);
    }

    @Override
    public int updateNewBuilding(DormBuild dormBuild) {
        return dormBuildMapper.updateById(dormBuild);
    }

    @Override
    public int deleteBuilding(Integer dormBuildId) {
        QueryWrapper<DormBuild> qw = new QueryWrapper<>();
        qw.eq("dormbuild_id", dormBuildId);
        return dormBuildMapper.delete(qw);
    }

    @Override
    public List<DormBuild> getBuildingId() {
        return dormBuildMapper.selectList(null);
    }
}
