package com.crush.weixin.controller;

import com.crush.weixin.commons.Result;
import com.crush.weixin.entity.*;
import com.crush.weixin.service.IWeixinService;
import com.crush.weixin.service.RoomService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.security.SecureRandom;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author ywk
 * @since 2025-2-27
 */
@Slf4j
@RestController
@RequestMapping("/room")
public class RoomController {

    /***
     *
     * 生成随机邀请码
     */
    // 字符池（包含数字、大写字母、小写字母）
    private static final String CHAR_POOL =
            "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    // 更安全的随机数生成器
    private static final SecureRandom secureRandom = new SecureRandom();




    /**
     * 生成包含数字和字母的4位随机码
     * @return 4位随机字符串（例：A3Fg）
     */
    private String generateRandomCode() {
        StringBuilder code = new StringBuilder(4);

        for (int i = 0; i < 4; i++) {
            // 生成0到61的随机索引
            int index = secureRandom.nextInt(CHAR_POOL.length());
            code.append(CHAR_POOL.charAt(index));
        }

        return code.toString();
    }

    /***
     * 下面是正常controller
     */

    @Autowired
    private RoomService roomService;



    @PostMapping("/create-room")
    public Room create_room(@RequestBody Room room) {
        log.info("Received room: {}", room);
        room.setStatus(1);
        String randomCode = generateRandomCode();
        room.setGroupCode(randomCode);
        String creator_id=room.getCreatorId();
        roomService.createRoom(room);//插入
        log.info("getdata: {}", roomService.getRoomByCreatorid(creator_id));
        return roomService.getRoomByCreatorid(creator_id);//返回把序号一类的存到本地

    }//能够成功创建房间存储数据了，还要能够存储相关人员的数据
    @PostMapping("/update-room-member")
    public void update_room_member(@RequestBody Room_member room_member) {
        log.info("Received room_member: {}", room_member);
        roomService.upadteRoomMember(room_member);
        //创建房间时，个人位置信息与房间号信息存到一个表中，后面需要实现扫描这个表找到所有和自己一个房间的并且显示，再后面就是任意两点的导航...
    }
    @PostMapping("/get-room-member")
    public List<Room_member> get_room_member(@RequestBody Integer groupId) {
        System.out.println("得到房间号"+groupId);
        System.out.println("房间成员的数据库数据"+roomService.getRoomMemberByRoomid(groupId));
        return roomService.getRoomMemberByRoomid(groupId);
    }

    @PostMapping("/join-room")
    public int join_room(@RequestBody String group_code) {
        System.out.println("得到邀请码"+group_code);
        System.out.println("是否能查到房间号："+roomService.selectByGroupCode(group_code));

        return roomService.selectByGroupCode(group_code);

    }
    @PostMapping("/full-room")
    public boolean full_room(@RequestBody String groupId) {
        System.out.println("房间人数是否满了："+roomService.full_room(groupId)
        );
        return roomService.full_room(groupId);
    }

    @PostMapping("/get-room")
    public Room get_room(@RequestBody Integer groupId) {
        System.out.println("得到房间号"+groupId);
        System.out.println("房间的数据库数据"+roomService.getRoomByRoomid(groupId));
        return roomService.getRoomByRoomid(groupId);
    }
    @PostMapping("/record-room-member")
    public void record_room_member(@RequestBody Room_member_record room_member_record) {
        System.out.println("记录的房间信息"+room_member_record);
        roomService.record_room_member(room_member_record);
    }

    @PostMapping("/get-past-rooms")
    public List<Room_member_record> get_past_rooms(@RequestBody String openid) {
        System.out.println("谁请求的曾经房间"+openid);
        System.out.println("返回的房间信息"+roomService.getRoomMemberRecordByOpenid(openid));
        return roomService.getRoomMemberRecordByOpenid(openid);
    }
    @PostMapping("/close-room")
    public void close_room(@RequestBody String openid) {
        roomService.close_room(openid);
        roomService.close_room_member(openid);
    }
    @GetMapping("/get-active-rooms")
    public List<Room> get_active_rooms() {
        return roomService.get_active_rooms();
    }
    @PostMapping("/verify-room-password")
    public boolean verify_room_password(@RequestBody Room room) {
        System.out.println("验证房间"+room.getGroupId()+"密码是否为："+room.getPasswd());
        return roomService.verify_room_password(room);
    }


}
