package com.example.springboot.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springboot.entity.AdjustRoom;
import com.example.springboot.entity.DormRoom;
import com.example.springboot.mapper.DormRoomMapper;
import com.example.springboot.service.DormRoomService;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class DormRoomServiceImpl extends ServiceImpl<DormRoomMapper, DormRoom> implements DormRoomService {

    @Resource
    private DormRoomMapper dormRoomMapper;

    @Override
    public int notFullRoom() {
        QueryWrapper<DormRoom> qw = new QueryWrapper<>();
        qw.apply("current_capacity < max_capacity");
        return Math.toIntExact(dormRoomMapper.selectCount(qw));
    }

    @Override
    public int addNewRoom(DormRoom dormRoom) {
        return dormRoomMapper.insert(dormRoom);
    }

    @Override
    public Page find(Integer pageNum, Integer pageSize, String search) {
        Page<DormRoom> page = new Page<>(pageNum, pageSize);
        QueryWrapper<DormRoom> qw = new QueryWrapper<>();
        if (search != null && !search.trim().isEmpty()) {
            qw.and(w -> w.like("dormroom_id", search).or().like("floor_num", search));
        }
        return dormRoomMapper.selectPage(page, qw);
    }

    @Override
    public int updateNewRoom(DormRoom dormRoom) {
        return dormRoomMapper.updateById(dormRoom);
    }

    @Override
    public int deleteRoom(Integer dormRoomId) {
        return dormRoomMapper.deleteById(dormRoomId);
    }

    @Override
    public int deleteBedInfo(String bedName, Integer dormRoomId, int calCurrentNum) {
        DormRoom room = dormRoomMapper.selectById(dormRoomId);
        if (room == null) {
            return 0;
        }
        if ("first_bed".equals(bedName)) {
            room.setFirstBed(null);
        } else if ("second_bed".equals(bedName)) {
            room.setSecondBed(null);
        } else if ("third_bed".equals(bedName)) {
            room.setThirdBed(null);
        } else if ("fourth_bed".equals(bedName)) {
            room.setFourthBed(null);
        }
        room.setCurrentCapacity(calCurrentNum);
        return dormRoomMapper.updateById(room);
    }

    @Override
    public DormRoom judgeHadBed(String username) {
        if (StringUtils.isEmpty(username)) {
            return null;
        }
        QueryWrapper<DormRoom> qw = new QueryWrapper<>();
        qw.and(w -> w.eq("first_bed", username).or().eq("second_bed", username)
                .or().eq("third_bed", username).or().eq("fourth_bed", username));
        return dormRoomMapper.selectOne(qw);
    }

    @Override
    public Long selectHaveRoomStuNum() {
        List<DormRoom> list = dormRoomMapper.selectList(null);
        long sum = 0;
        for (DormRoom r : list) {
            sum += r.getCurrentCapacity();
        }
        return sum;
    }

    @Override
    public Long getEachBuildingStuNum(int dormBuildId) {
        QueryWrapper<DormRoom> qw = new QueryWrapper<>();
        qw.eq("dormbuild_id", dormBuildId);
        List<DormRoom> list = dormRoomMapper.selectList(qw);
        long sum = 0;
        for (DormRoom r : list) {
            sum += r.getCurrentCapacity();
        }
        return sum;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int adjustRoomUpdate(AdjustRoom adjustRoom) {
        String username = adjustRoom.getUsername();
        int curRoomId = adjustRoom.getCurrentRoomId();
        int curBedId = adjustRoom.getCurrentBedId();
        int toRoomId = adjustRoom.getTowardsRoomId();
        int toBedId = adjustRoom.getTowardsBedId();

        DormRoom fromRoom = dormRoomMapper.selectById(curRoomId);
        DormRoom toRoom = dormRoomMapper.selectById(toRoomId);
        if (fromRoom == null || toRoom == null || StringUtils.isEmpty(username)) {
            return 0;
        }

        String onCur = usernameAtBed(fromRoom, curBedId);
        if (!username.equals(onCur)) {
            return 0;
        }

        if (curRoomId == toRoomId && curBedId == toBedId) {
            return -2;
        }

        String onTarget = usernameAtBed(toRoom, toBedId);
        if (StringUtils.isNotEmpty(onTarget)) {
            if (!username.equals(onTarget)) {
                return -2;
            }
            return -2;
        }

        if (curRoomId == toRoomId) {
            setUsernameAtBed(fromRoom, curBedId, null);
            setUsernameAtBed(fromRoom, toBedId, username);
            return dormRoomMapper.updateById(fromRoom);
        }

        setUsernameAtBed(fromRoom, curBedId, null);
        fromRoom.setCurrentCapacity(fromRoom.getCurrentCapacity() - 1);
        dormRoomMapper.updateById(fromRoom);

        setUsernameAtBed(toRoom, toBedId, username);
        toRoom.setCurrentCapacity(toRoom.getCurrentCapacity() + 1);
        return dormRoomMapper.updateById(toRoom);
    }

    @Override
    public DormRoom checkRoomState(Integer dormRoomId) {
        DormRoom room = dormRoomMapper.selectById(dormRoomId);
        if (room == null) {
            return null;
        }
        if (room.getCurrentCapacity() >= room.getMaxCapacity()) {
            return null;
        }
        return room;
    }

    @Override
    public DormRoom checkRoomExist(Integer dormRoomId) {
        return dormRoomMapper.selectById(dormRoomId);
    }

    @Override
    public DormRoom checkBedState(Integer dormRoomId, int bedNum) {
        DormRoom room = dormRoomMapper.selectById(dormRoomId);
        if (room == null) {
            return null;
        }
        String u = usernameAtBed(room, bedNum);
        if (StringUtils.isEmpty(u)) {
            return room;
        }
        return null;
    }

    private static String usernameAtBed(DormRoom r, int bedId) {
        switch (bedId) {
            case 1:
                return r.getFirstBed();
            case 2:
                return r.getSecondBed();
            case 3:
                return r.getThirdBed();
            case 4:
                return r.getFourthBed();
            default:
                return null;
        }
    }

    private static void setUsernameAtBed(DormRoom r, int bedId, String username) {
        switch (bedId) {
            case 1:
                r.setFirstBed(username);
                break;
            case 2:
                r.setSecondBed(username);
                break;
            case 3:
                r.setThirdBed(username);
                break;
            case 4:
                r.setFourthBed(username);
                break;
            default:
                break;
        }
    }
}
