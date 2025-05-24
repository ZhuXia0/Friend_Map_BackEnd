package com.crush.weixin.entity; // 根据实际包路径修改

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 房间实体类
 * </p>
 *
 * @author ywk
 * @since 2025-3-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("group") // 对应数据库表名
public class Room implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "group_id", type = IdType.AUTO)
    private Integer groupId;



    /**
     * 创建者ID
     */
    private String creatorId;

    /**
     * 房间邀请码
     */
    private String groupCode;

    /**
     * 房间状态（0-未开始 1-进行中 2-已结束）
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createAt;

    /**
     * 更新时间
     */
    private LocalDateTime updateAt;

    /**
     * 房间名称
     */
    private String groupName;

    /**
     * 房间密码
     */
    private String passwd;

    /**
     * 是否有密码（0-无 1-有）
     */
    private Integer hasPasswd;

    /**
     * 当前人数
     */
    private Integer numberPeople;

    /**
     * 房间简介
     */
    private String introduction;

    // 保留显式getter/setter（与示例风格保持一致）
    public Integer getGroupId() {
        return groupId;
    }

    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }

    public String getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public Integer getHasPasswd() {
        return hasPasswd;
    }

    public void setHasPasswd(Integer hasPasswd) {
        this.hasPasswd = hasPasswd;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    public Integer getNumberPeople() {
        return numberPeople;
    }

    public void setNumberPeople(Integer numberPeople) {
        this.numberPeople = numberPeople;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }


}