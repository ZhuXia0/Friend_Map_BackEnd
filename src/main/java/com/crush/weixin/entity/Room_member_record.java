package com.crush.weixin.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Room_member_record implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;                  // 自增主键
    private int groupId;             // 群组ID
    private String memberId;         // 成员ID
    private String nickname;         // 昵称
    private int numberPeople;        // 人数
    private String introduction;     // 介绍
    private String groupName;       // 群组名称
    private LocalDateTime createAt;  // 创建时间

    // Getter 和 Setter 方法
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getGroupId() {
        return groupId;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public int getNumberPeople() {
        return numberPeople;
    }

    public void setNumberPeople(int numberPeople) {
        this.numberPeople = numberPeople;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    @Override
    public String toString() {
        return "GroupMemberRecord{" +
                "id=" + id +
                ", groupId=" + groupId +
                ", memberId='" + memberId + '\'' +
                ", nickname='" + nickname + '\'' +
                ", numberPeople=" + numberPeople +
                ", introduction='" + introduction + '\'' +
                ", groupName='" + groupName + '\'' +
                ", createAt=" + createAt +
                '}';
    }
}