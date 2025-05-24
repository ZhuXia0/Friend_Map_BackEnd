package com.crush.weixin.entity;
import com.baomidou.mybatisplus.annotation.*;

import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 成员实体类
 * </p>
 *
 * @author ywk
 * @since 2025-3-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("group_member")
public class Room_member implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 成员ID（主键）
     */
    @TableId(value = "member_id", type = IdType.AUTO)
    private String memberId;

    /**
     * 房间ID（外键）
     */
    private Integer roomId;

    /**
     * 加入时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime joinedAt;

    /**
     * 是否仍在房间内（0-否 1-是）
     */
    private Integer stillIn;

    /**
     * 成员纬度
     */
    private String memberLatitude;

    /**
     * 成员经度
     */
    private String memberLongitude;


    /**
     *昵称
     */
    private String nickname;

    /**
     *头像
     */
    private String avatarUrl;

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public Integer getRoomId() {
        return roomId;
    }

    public void setRoomId(Integer roomId) {
        this.roomId = roomId;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
    }

    public Integer getStillIn() {
        return stillIn;
    }

    public void setStillIn(Integer stillIn) {
        this.stillIn = stillIn;
    }

    public String getMemberLatitude() {
        return memberLatitude;
    }

    public void setMemberLatitude(String memberLatitude) {
        this.memberLatitude = memberLatitude;
    }

    public String getMemberLongitude() {
        return memberLongitude;
    }

    public void setMemberLongitude(String memberLongitude) {
        this.memberLongitude = memberLongitude;
    }
}
