package com.crush.weixin.mapper;
import com.crush.weixin.entity.Room;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.crush.weixin.entity.Room_member;
import com.crush.weixin.entity.Room_member_record;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author ywk
 * @since 2025.3.19
 */
@Mapper
public interface RoomMapper extends BaseMapper<Room> {
    int createRoom(Room room);
    Room getRoomByCreatorid(String creatorid);
    int updateRoomMember(Room_member room_member);
    List<Room_member> getRoomMemberByRoomId(Integer roomId);
    int selectByGroupCode(String groupCode);
    Room getRoomByRoomid(Integer roomid);
    int record_room_member(Room_member_record room_member_record);
    List<Room_member_record> getRoomMemberRecordByOpenid(String openid);
    int close_room(String openid);
    int close_room_member(String openid);
    List<Room> get_active_rooms();
    boolean verify_room_password(Room room);
    boolean full_room(String groupId);
}
