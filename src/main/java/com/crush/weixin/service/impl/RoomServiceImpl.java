package com.crush.weixin.service.impl;

import cn.hutool.core.lang.UUID;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.crush.weixin.commons.Result;
import com.crush.weixin.entity.*;
import com.crush.weixin.mapper.RoomMapper;
import com.crush.weixin.mapper.WeixinMapper;
import com.crush.weixin.service.IWeixinService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.crush.weixin.service.RoomService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author ywk
 * @since 2025-2-27
 */
@Slf4j
@Service
public class RoomServiceImpl extends ServiceImpl<RoomMapper, Room> implements RoomService {
    @Autowired
    private RoomMapper roomMapper;

    public int createRoom(Room room){
        return roomMapper.createRoom(room);
    }

    public Room getRoomByCreatorid(String creatorid)
    {
        return roomMapper.getRoomByCreatorid(creatorid);
    }

    public int upadteRoomMember(Room_member member)
    {
        return roomMapper.updateRoomMember(member);
    }

    public List<Room_member> getRoomMemberByRoomid(Integer roomid){
        return roomMapper.getRoomMemberByRoomId(roomid);
    }

    public int selectByGroupCode(String groupCode)
    {
        return roomMapper.selectByGroupCode(groupCode);
    }

    public Room  getRoomByRoomid(Integer roomid)
    {
        return roomMapper.getRoomByRoomid(roomid);
    }

    public void record_room_member(Room_member_record room_member_record)
    {
        roomMapper.record_room_member(room_member_record);
    }
    public List<Room_member_record> getRoomMemberRecordByOpenid(String openid)
    {
        return roomMapper.getRoomMemberRecordByOpenid(openid);
    }
    public void close_room(String openid)
    {
        roomMapper.close_room(openid);
    }
    public void close_room_member(String openid)
    {
        roomMapper.close_room_member(openid);
    }
    public List<Room> get_active_rooms()
    {
        return roomMapper.get_active_rooms();
    }

    public boolean verify_room_password(Room room)
    {
        return roomMapper.verify_room_password(room);
    }
    public boolean full_room(String groupId)
    {
        return roomMapper.full_room(groupId);
    }


}
