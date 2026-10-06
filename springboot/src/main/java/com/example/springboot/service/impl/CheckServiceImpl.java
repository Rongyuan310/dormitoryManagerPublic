package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.Check;
import com.example.springboot.entity.DormRoom;
import com.example.springboot.mapper.CheckMapper;
import com.example.springboot.service.CheckService;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@Service
public class CheckServiceImpl extends ServiceImpl<CheckMapper, Check> implements CheckService {

    @Resource
    private CheckMapper checkMapper;

    @Override
    public int addNewOrder(Check check) {
        return checkMapper.insert(check);
    }
    @Override
    public int addNewOrderWithValidation(Check check) {
        String grade = check.getGrade();
        if (!"优秀".equals(grade) && !"良好".equals(grade) && !"合格".equals(grade) && !"不合格".equals(grade)) {
            return -1;  // 评分等级无效
        }
        LambdaQueryWrapper<Check> qw = new LambdaQueryWrapper<>();
        qw.eq(Check::getRoomid, check.getRoomid());
        qw.likeRight(Check::getDate,check.getDate().substring(0,10));
        long count = this.count(qw);
        if (count > 0) {
            return -2;  
        }
        return checkMapper.insert(check);
    }
    @Override
    public int updateNewOrder(Check check) {
        return checkMapper.updateById(check);
    }
    /**
     * #### 更新 `PUT /check/updateWithValidation` 🔥
    1. 校验传入的 `id` 对应的记录必须存在
    2. 如果修改了 `roomid` 和 `date`，需校验新组合不与其他记录冲突
    3. 只更新前端传入的非空字段（**部分更新**），使用 `UpdateWrapper` 实现
    4. 记录不存在返回 `Result.error("-1", "检查记录不存在")`
     */
    @Override
    public int updateNewOrderWithValidation(Check check) {
        int id = check.getId();
        Check recordCheck = checkMapper.selectById(id);
        if (recordCheck == null) {
            return -3;
        }
        String grade = check.getGrade();
        if (!"优秀".equals(grade) && !"良好".equals(grade) && !"合格".equals(grade) && !"不合格".equals(grade)) {
            return -1;  // 评分等级无效
        }

        UpdateWrapper<Check> uw = new UpdateWrapper<>();
        uw.eq("id", id);
        if (StringUtils.isNotEmpty(check.getOperatorName())) {
            uw.set("operatorName", check.getOperatorName());
        }
        if (check.getRoomid() != 0) {
            uw.set("roomid", check.getRoomid());
        }
        if (StringUtils.isNotEmpty(grade)) {
            uw.set("grade", grade);
        }
        if (StringUtils.isNotEmpty(check.getReason())) {
            uw.set("reason", check.getReason());
        }
        if (StringUtils.isNotEmpty(check.getDate())) {
            uw.set("date", check.getDate());
        }
        return checkMapper.update(null, uw);
    }

    @Override
    public Page find(Integer pageNum, Integer pageSize, String search, String date1, String date2, Integer dormRoomId) {
        Page<Check> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Check> qw = new QueryWrapper<>();
        if (dormRoomId != null) {
            qw.eq("roomid", dormRoomId);
        }
        if (StringUtils.isNotEmpty(date1) && StringUtils.isNotEmpty(date2)) {
            try {
                qw.le("date", convertDate(date2));
                qw.ge("date", convertDate(date1));
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        qw.orderByDesc("date");
        return checkMapper.selectPage(page, qw);
    }

    @Override
    public Page individualFind(Integer pageNum, Integer pageSize, String search, String name) {
        Page<Check> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Check> qw = new QueryWrapper<>();
        qw.eq("operatorName", name);
        qw.orderByDesc("date");
        return checkMapper.selectPage(page, qw);
    }

    @Override
    public int deleteOrder(Integer id) {
        return checkMapper.deleteById(id);
    }

    private static String convertDate(String strDate) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
        Date myDate = dateFormat.parse(strDate.replace("Z", "+0000"));
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return df.format(myDate);
    }

    @Override
    public Page<Check> findByIdPage(Integer pageNum, Integer pageSize, Integer dormRoomId) {
        Page<Check> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Check> qw = new QueryWrapper<>();
        if (dormRoomId != null) {
            qw.eq("roomid", dormRoomId);
        }
        return checkMapper.selectPage(page, qw);
    }

    /**
     * 按日期范围删除记录，返回删除条数
     */
    @Override
    public int deleteByDateRange(String startDate, String endDate) {
        LambdaQueryWrapper<Check> qw = new LambdaQueryWrapper<>();
        qw.between(Check::getDate, startDate, endDate);
        return checkMapper.delete(qw);
    }

    /**
     * 按日期范围分页查询
     */
    @Override
    public Page<Check> findByRange(Integer pageNum, Integer pageSize, String startDate, String endDate) {
        Page<Check> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Check> qw = new LambdaQueryWrapper<>();
        qw.between(Check::getDate, startDate, endDate);
        qw.orderByDesc(Check::getDate);
        return checkMapper.selectPage(page, qw);
    }
}
