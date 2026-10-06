package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.LostFound;
import com.example.springboot.mapper.LostFoundMapper;
import com.example.springboot.service.LostFoundService;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class LostFoundServiceImpl extends ServiceImpl<LostFoundMapper, LostFound> implements LostFoundService {

    @Resource
    private LostFoundMapper lostFoundMapper;

    /**
     * 新增：create_time 后端填当前时间，status 默认 pending
     */
    @Override
    public int addLostFound(LostFound lostFound) {
        if (StringUtils.isEmpty(lostFound.getCreateTime())) {
            lostFound.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        }
        if (StringUtils.isEmpty(lostFound.getStatus())) {
            lostFound.setStatus("pending");
        }
        return lostFoundMapper.insert(lostFound);
    }

    /**
     * 删除：仅允许删除 status=closed 的记录
     * 返回值：1-成功，-1-仅允许删除已关闭的记录，-2-记录不存在
     */
    @Override
    public int deleteLostFound(Integer id) {
        LostFound record = lostFoundMapper.selectById(id);
        if (record == null) {
            return -2;
        }
        if (!"closed".equals(record.getStatus())) {
            return -1;
        }
        return lostFoundMapper.deleteById(id);
    }

    /**
     * 更新状态：仅允许 claimed / closed
     * 返回值：-1-无效的状态值，否则返回影响行数
     */
    @Override
    public int updateStatusLostFound(Integer id, String status) {
        if (!"claimed".equals(status) && !"closed".equals(status)) {
            return -1;
        }
        UpdateWrapper<LostFound> uw = new UpdateWrapper<>();
        uw.eq("id", id).set("status", status);
        return lostFoundMapper.update(null, uw);
    }

    /**
     * 更新全字段：记录不存在返回 -2
     */
    @Override
    public int updateLostFound(LostFound lostFound) {
        LostFound record = lostFoundMapper.selectById(lostFound.getId());
        if (record == null) {
            return -2;
        }
        return lostFoundMapper.updateById(lostFound);
    }

    /**
     * 分页查询：按 item_name 模糊搜索
     */
    @Override
    public Page<LostFound> find(Integer pageNum, Integer pageSize, String search) {
        Page<LostFound> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<LostFound> qw = new LambdaQueryWrapper<>();
        if (StringUtils.isNotEmpty(search)) {
            qw.like(LostFound::getItemName, search);
        }
        qw.orderByDesc(LostFound::getCreateTime);
        return lostFoundMapper.selectPage(page, qw);
    }
}
