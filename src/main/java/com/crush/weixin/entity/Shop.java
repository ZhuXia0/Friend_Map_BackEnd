package com.crush.weixin.entity;


import java.time.LocalDateTime;
import java.io.Serializable;


public class Shop implements Serializable {



    private Integer id;
    private String shopid; // 如："B0FFHGV6FV"


    private String location;

    private String name;     // 如："同科大厦"
    private String description; // 如："舜华路街道济南市高新区舜风路322号"
    private String image;    // 图片URL
    private String openid;   // 微信用户openid

    private LocalDateTime createTime; // 添加时间

    // Getter和Setter
    public String getShopid() {
        return shopid;
    }


    public void setShopid(String shopid) {
        this.shopid = shopid;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public Integer getId() {
        return id;
    }


    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
}
