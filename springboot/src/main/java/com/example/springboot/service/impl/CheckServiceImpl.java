package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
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
    public int updateNewOrder(Check check) {
        return checkMapper.updateById(check);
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
}
