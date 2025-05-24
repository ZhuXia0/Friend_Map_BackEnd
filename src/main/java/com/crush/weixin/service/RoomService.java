package com.crush.weixin.service;
import com.crush.weixin.commons.Result;
import com.crush.weixin.entity.*;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ywk
 * @since 2025.3.30
 */
public interface RoomService {
    int createRoom(Room room);
    Room getRoomByCreatorid(String creatorid);
    int upadteRoomMember(Room_member member);
    List<Room_member> getRoomMemberByRoomid(Integer roomid);
    int selectByGroupCode(String groupCode);
    Room getRoomByRoomid(Integer roomid);
    void record_room_member(Room_member_record room_member_record);
    List<Room_member_record> getRoomMemberRecordByOpenid(String openid);
    void close_room(String openid);
    void close_room_member(String openid);
    List<Room> get_active_rooms();
    boolean verify_room_password(Room room);
    boolean full_room(String groupId);
}
